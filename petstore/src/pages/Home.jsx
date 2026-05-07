
import PetCard from "../components/Petcard";
import axios from "axios"
import { useEffect, useState } from "react";

function Home() {
  const [pets, setPets] = useState([]);

    useEffect(() => {
        axios.get("http://localhost:8080/pets/getall")
        .then(res => {
          setPets(res.data)
          console.log(res.data)
        })
        .catch(error => console.error(error));
        
             
    }, []);

  return (
    <div>

  

      <h1 className="hero-title">Welcome to PetStore</h1>

      <div className="pet-container">

    <div className="pet-container">

  {pets.map((pet) => {
    return (
      <div className="pet-card" key={pet.id}>
        <img className="pet-image" src={pet.image} alt={pet.name} />

        <div className="pet-details">
          <h3>{pet.name}</h3>
          <p><b>Age:</b> {pet.age}</p>
          <p><b>Breed:</b> {pet.breed}</p>
          <p><b>Price:</b> ₹{pet.price}</p>
          <p><b>Gender:</b> {pet.gender}</p>
          <p><b>Status:</b> {pet.status}</p>

        </div> 
      </div>  
    );
  })}
</div>
    

       
 </div>

      

    </div>
  );
}

export default Home;