import { useEffect, useState } from "react";
import { getLeaderboard } from "../Api/api";

export default function Leaderboard() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    getLeaderboard(7)
      .then(res => setUsers(res.data))
      .catch(err => console.error(err));
  }, []);
  

  return (
    <div className="bg-gray-800 p-4 rounded-lg shadow text-white">
      <h2 className="text-xl font-bold mb-3">
        Top 5 Users (Last 24 hrs)
      </h2>

      {users.map((user, i) => (
        <div key={i} className="flex justify-between border-b border-gray-700 py-2">
          <span>{i + 1}. {user[0]}</span>
          <span>{user[1]} ⭐</span>
        </div>
      ))}
    </div>
  );
}
