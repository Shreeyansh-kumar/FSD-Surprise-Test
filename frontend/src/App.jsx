import "./App.css";
import Login from "./Login";
import AddEntry from "./AddEntry";
import Dashboard from "./Dashboard";

function App() {

  const logout = () => {
    localStorage.removeItem("token");
    alert("Logged out successfully 🔓");
  };

  return (
    <div className="app">
      <div className="container">
        <h1>🔥 Burnout Detector</h1>

        <Login />
        <AddEntry />
        <Dashboard />

        <button onClick={logout}>Logout 🔓</button>
      </div>
    </div>
  );
}

export default App;