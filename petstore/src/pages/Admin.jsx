import { useEffect, useState } from "react";
import axios from "axios";
import "../App.css";

function Admin() {
  const [pets, setPets] = useState([]);
  const [view, setView] = useState("getPets");

  const [form, setForm] = useState({
    name: "",
    breed: "",
    age: "",
    gender: "",
    price: "",
    image: ""
  });

  const [showModal, setShowModal] = useState(false);
  const [selectedPet, setSelectedPet] = useState(null);

  const BASE_URL = "http://localhost:8080/pets";

  // GET ALL PETS  -> /getall
  const fetchPets = async () => {
    try {
      const res = await axios.get(`${BASE_URL}/getall`);
      setPets(res.data);
    } catch (err) {
      console.error("FETCH ERROR:", err);
    }
  };

  useEffect(() => {
    fetchPets();
  }, []);    

  // HANDLE INPUT
  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  // ADD PET -> /add
  const addPet = async () => {
    try {
      const payload = {
        ...form,
        age: Number(form.age),
        price: Number(form.price)
      };

      await axios.post(`${BASE_URL}/add`, payload);

      alert("Pet Added");

      setForm({
        name: "",
        breed: "",
        age: "",
        gender: "",
        price: "",
        image: ""
      });

      fetchPets();
      setView("getPets");

    } catch (err) {
      console.error("ADD ERROR:", err);
      alert("Add failed");
    }
  };

  // DELETE PET -> /deleteby/{id}
  const deletePet = async (id) => {
    try {
      await axios.delete(`${BASE_URL}/deleteby/${id}`);
      fetchPets();
    } catch (err) {
      console.error("DELETE ERROR:", err);
    }
  };

  // OPEN UPDATE MODAL
  const updatePet = (pet) => {
    setSelectedPet(pet);
    setForm(pet);
    setShowModal(true);
  };

  // UPDATE PET -> /updateby/{id}
  const handleUpdate = async () => {
    try {
      const payload = {
        ...form,
        age: Number(form.age),
        price: Number(form.price)
      };

      await axios.put(`${BASE_URL}/updateby/${selectedPet.id}`, payload);

      alert("Pet Updated");

      setShowModal(false);
      setSelectedPet(null);

      fetchPets();

    } catch (err) {
      console.error("UPDATE ERROR:", err);
      alert("Update failed");
    }
  };

  return (
    <div className="admin-layout">

    

      {/* SIDEBAR */}
      <div className="sidebar">
        <h2>Admin</h2>
        <button onClick={() => setView("getPets")}>Get Pets</button>
        <button onClick={() => setView("addPet")}>Add Pet</button>
      </div>

      {/* MAIN */}
      <div className="admin-container">
        <h1 className="admin-title">Admin Panel</h1>

        {/* ADD PET */}
        {view === "addPet" && (
          <div className="admin-form">
            <input name="name" placeholder="Name" value={form.name} onChange={handleChange} />
            <input name="breed" placeholder="Breed" value={form.breed} onChange={handleChange} />
            <input name="age" placeholder="Age" value={form.age} onChange={handleChange} />
            <input name="gender" placeholder="Gender" value={form.gender} onChange={handleChange} />
            <input name="price" placeholder="Price" value={form.price} onChange={handleChange} />
            <input name="image" placeholder="Image URL" value={form.image} onChange={handleChange} />

            <button onClick={addPet}>Add Pet</button>
          </div>
        )}

        {/* GET PETS */}
        {view === "getPets" && (
          <>
            {pets.length === 0 ? (
              <p>No pets found</p>
            ) : (
              <div className="admin-list">
                {pets.map((pet) => (
                  <div key={pet.id} className="admin-card">
                    <img src={pet.image} alt={pet.name} />
                    <div className="card-content">
                      <h3>{pet.name}</h3>
                      <p>{pet.breed}</p>
                      <p>Age: {pet.age}</p>
                      <p className="price">₹{pet.price}</p>

                      <button onClick={() => updatePet(pet)}>Update</button>
                      <button onClick={() => deletePet(pet.id)}>Delete</button>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </>
        )}

        {/* UPDATE MODAL */}
        {showModal && (
          <div className="modal">
            <div className="modal-content">
              <h2 style={{ color: "black" }}>Update Pet</h2>

              <input name="name" value={form.name} onChange={handleChange} />
              <input name="breed" value={form.breed} onChange={handleChange} />
              <input name="age" value={form.age} onChange={handleChange} />
              <input name="gender" value={form.gender} onChange={handleChange} />
              <input name="price" value={form.price} onChange={handleChange} />
              <input name="image" value={form.image} onChange={handleChange} />

              <button onClick={handleUpdate}>Save</button>
              <button onClick={() => setShowModal(false)}>Cancel</button>
            </div>
          </div>
        )}

      </div>
    </div>
  );
}

export default Admin;