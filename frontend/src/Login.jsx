import { useState } from "react";

export default function Login() {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [loading, setLoading] = useState(false);

    const login = async () => {

        if (!email || !password) {
            alert("Enter credentials ⚠️");
            return;
        }

        setLoading(true);

        try {
            const res = await fetch("http://localhost:8080/api/auth/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ email, password })
            });

            // ❌ invalid credentials
            if (!res.ok) {
                alert("Invalid credentials ❌");
                setLoading(false);
                return;
            }

            const token = await res.text();

            console.log("TOKEN:", token); // 🔥 debug

            localStorage.setItem("token", token);

            alert("Login successful 🚀");

        } catch (err) {
            console.error(err);
            alert("Login failed ❌");
        }

        setLoading(false);
    };

    return (
        <div>
            <input placeholder="📧 Email" onChange={e => setEmail(e.target.value)} />
            <input placeholder="🔒 Password" type="password" onChange={e => setPassword(e.target.value)} />

            <button onClick={login}>
                {loading ? "Logging in..." : "Login 🚀"}
            </button>
        </div>
    );
}