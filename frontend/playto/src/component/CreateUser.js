import { useState } from "react";
import { createUser } from "../Api/api";

export default function CreateUser() {
  const [username, setUsername] = useState("");

  const handleCreate = async () => {
    try {
      const res = await createUser(username);
      alert(`User created! ID = ${res.data.id}`);
      localStorage.setItem("userId", res.data.id); // save user id
    } catch (err) {
      console.error(err);
      alert("Failed to create user");
    }
  };

  return (
    <div className="bg-gray-800 p-4 rounded text-white mb-4">
      <h3 className="font-bold">Create User</h3>

      <input
        className="bg-gray-700 p-2 rounded w-full mt-2"
        placeholder="Enter username"
        value={username}
        onChange={e => setUsername(e.target.value)}
      />

      <button
        className="bg-green-500 px-3 py-1 mt-2 rounded"
        onClick={handleCreate}
      >
        Create User
      </button>
    </div>
  );
}
