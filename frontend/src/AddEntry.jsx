import { useState } from "react";

export default function AddEntry() {

    const [study, setStudy] = useState("");
    const [sleep, setSleep] = useState("");
    const [mood, setMood] = useState("");
    const [stress, setStress] = useState("");

    const submit = async () => {

        const token = localStorage.getItem("token");

        if (!token) {
            alert("Please login first ⚠️");
            return;
        }

        if (!study || !sleep || !mood || !stress) {
            alert("Fill all fields");
            return;
        }

        try {
            await fetch("http://localhost:8080/api/entries", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": "Bearer " + token
                },
                body: JSON.stringify({
                    studyHours: study,
                    sleepHours: sleep,
                    mood: mood,
                    stress: stress
                })
            });

            alert("Entry saved 📊");

        } catch (err) {
            alert("Error saving entry ❌");
        }
    };

    return (
        <div>
            <input placeholder="📘 Study Hours" onChange={e => setStudy(e.target.value)} />
            <input placeholder="😴 Sleep Hours" onChange={e => setSleep(e.target.value)} />
            <input placeholder="🙂 Mood (1-5)" onChange={e => setMood(e.target.value)} />
            <input placeholder="🔥 Stress (1-5)" onChange={e => setStress(e.target.value)} />

            <button onClick={submit}>Add Daily Entry 📊</button>
        </div>
    );
}