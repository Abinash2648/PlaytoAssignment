import "./output.css";
import Feed from "./component/Feed";
import Leaderboard from "./component/Leaderboard";
import CreateUser from "./component/CreateUser";

export default function App() {
  return (
    <div className="bg-gray-900 min-h-screen text-white p-6">
      <h1 className="text-3xl font-bold text-center mb-6">
        Playto Community Feed
      </h1>

      <CreateUser />

      <div className="grid grid-cols-3 gap-6">
        <div className="col-span-2">
          <Feed />
        </div>

        <div>
          <Leaderboard />
        </div>
      </div>
    </div>
  );
}
