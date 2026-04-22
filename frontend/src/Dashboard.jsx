import { useState } from "react";

export default function Dashboard() {

    const [status, setStatus] = useState("");

    const getStatus = async () => {

        const token = localStorage.getItem("token");

        console.log("TOKEN:", token); // 🔥 debug

        // ✅ Token safety check
        if (!token || token === "null" || token === "undefined") {
            alert("Please login first ⚠️");
            return;
        }

        try {
            const res = await fetch("http://localhost:8080/api/entries/burnout", {
                method: "GET",
                headers: {
                    "Authorization": "Bearer " + token
                }
            });

            console.log("STATUS CODE:", res.status); // 🔥 debug

            const data = await res.text();

            console.log("RESPONSE:", data); // 🔥 debug

            setStatus(data);

        } catch (err) {
            console.error(err);
            alert("Error fetching burnout ❌");
        }
    };

    const getClass = () => {
        if (status === "HIGH") return "status high";
        if (status === "MEDIUM") return "status medium";
        if (status === "LOW") return "status low";
        return "status";
    };

    const getMessage = () => {
        if (status === "HIGH") return "🔥 HIGH BURNOUT";
        if (status === "MEDIUM") return "⚠️ MEDIUM BURNOUT";
        if (status === "LOW") return "✅ LOW BURNOUT";
        if (status === "No Data") return "📊 Add entry first";
        if (status === "Error") return "❌ Server error";
        return "";
    };

    return (
        <div>
            <button onClick={getStatus}>Check Burnout 🔍</button>

            {status && (
                <div className={getClass()}>
                    {getMessage()}
                </div>
            )}
        </div>
    );
}