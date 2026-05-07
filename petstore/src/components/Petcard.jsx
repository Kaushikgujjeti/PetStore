import React from "react";


function PetCard({ name, type, age, image }) {
  return (
    <div className="pet-card">

     <img
  src={`/images/${image}`}
        alt={name}
        className="pet-img"
      />

      <div className="pet-info">
        <h3 className="pet-name">{name}</h3>

        <p className="pet-type">
          Type: {type}
        </p>

        <p className="pet-age">
          Age: {age}
        </p>

        <button className="pet-btn">
          View Details
        </button>
      </div>

    </div>
  );
}

export default PetCard;