import {Link}from "react-router-dom"
function Home()
{
    return(
        <>
        <h1> Wellcome to home page...</h1>
        <Link to="/log">login here</Link>
        <br></br>
        <Link to="/reg">register here</Link>
        </>
    );
}
export default Home