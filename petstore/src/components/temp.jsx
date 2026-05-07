import { useEffect, useState } from "react";
import axios from "axios";
import "../App.css";

function UserDashboard() {
  const [pets, setPets] = useState([]);
  const [user, setUser] = useState(null);

  // get stored user from login
  const storedUser = JSON.parse(localStorage.getItem("user"));

  useEffect(() => {
    if (!storedUser) {
      window.location.href = "/";
      return;
    }

    fetchUser();
    fetchPets();
  }, []);

  // fetch user using YOUR backend API
  const fetchUser = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8080/users/getBy/${storedUser.id}`
      );
      setUser(res.data);
    } catch (err) {
      console.log("User fetch error:", err);
    }
  };

  // fetch all pets
  const fetchPets = async () => {
    try {
      const res = await axios.get(
        "http://localhost:8080/pets/getAllPets"
      );
      setPets(res.data);
    } catch (err) {
      console.log("Pets fetch error:", err);
    }
  };

  // logout
  const handleLogout = () => {
    localStorage.removeItem("user");
    window.location.href = "/";
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>User Dashboard</h2>

      {user ? (
        <div>
          <h3>Welcome, {user.name}</h3>
          <p>Email: {user.email}</p>
        </div>
      ) : (
        <p>Loading user...</p>
      )}

      <button onClick={handleLogout}>Logout</button>

      <h3>Available Pets</h3>

      <div style={{ display: "flex", flexWrap: "wrap", gap: "20px" }}>
        {pets.map((pet) => (
          <div
            key={pet.id}
            style={{
              border: "1px solid #ccc",
              padding: "10px",
              width: "200px",
            }}
          >
            <img
              src={pet.image || "https://via.placeholder.com/150"}
              alt={pet.name}
              style={{
                width: "100%",
                height: "150px",
                objectFit: "cover",
              }}
            />

            <h4>{pet.name}</h4>
            <p>Breed: {pet.breed}</p>
            <p>Age: {pet.age}</p>
            <p>Price: ₹{pet.price}</p>

            <button>Adopt</button>
          </div>
        ))}
      </div>
    </div>
  );
}

export default UserDashboard;