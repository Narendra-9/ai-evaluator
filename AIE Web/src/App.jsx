import "./App.css";
import { BrowserRouter } from "react-router-dom";
import "../src/assets/styles/Theme.css";
import MyRoutes from "./components/routes/MyRoutes";
import { Toaster } from "react-hot-toast";
import { UserProvider } from "./context/UserContext";

function App() {
  return (
    <BrowserRouter>
      <UserProvider>
        <Toaster />
        <MyRoutes />
      </UserProvider>
    </BrowserRouter>
  );
}

export default App;
