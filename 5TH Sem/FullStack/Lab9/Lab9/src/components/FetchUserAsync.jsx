import React, { useEffect, useState } from "react";

const FetchUserAsync = () => {
    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchUsers = async () => {
            setLoading(true);
            try{
                const response = await fetch("https://jsonplaceholder.typicode.com/users");
                if (!response.ok) {
                    throw new Error("Failed to fetch users: " + response.statusText);
                }
                const data = await response.json();
                setUsers(data);
            }
            catch(err){
                setError(err.message);
            }
            finally{
                setLoading(false);
            }

        };
        fetchUsers();
    },[]);

    if(loading)return <h3>Loading...</h3>;
    if(error)return <h3 style={{color:"red"}}>{error}</h3>;

  return (
    <div style={{ padding: "20px" }}>
      <h2>User Details (from JSONPlaceholder Using Async-Await)</h2>
      <table border="1" cellPadding="5" style={{ borderCollapse: "collapse" }}>
        <thead style={{ backgroundColor: "#f2f2f2" }}>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>City</th>
            <th>Latitude</th>
            <th>Longitude</th>
          </tr>
        </thead>
        <tbody>
          {users.map((user) => (
            <tr key={user.id}>
              <td>{user.id}</td>
              <td>{user.name}</td>
              <td>{user.email}</td>
              <td>{user.address.city}</td>
              <td>{user.address.geo.lat}</td>
              <td>{user.address.geo.lng}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default FetchUserAsync
