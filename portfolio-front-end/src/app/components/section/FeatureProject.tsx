"use client"

import { CardImage, type Project } from "@/components/common/ProjectCard";
import { useEffect, useState } from "react";

export default function FeatureProject() {

  const [projects, setProjects] = useState<Project[]>([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    async function getProject() {
      
      try {
        
        const response = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/project`);
        
        if(!response.ok){
            throw new Error("Fail to fetch get project!");
        }

        const data = await response.json();

        setProjects(data);

      } catch(error) {
        console.error(error);
        setError("Could NOT LOAD Project!");

      } finally{
          setLoading(false);
      }
      
    }

    getProject();

  }, []);

  // It was the same as the {loading && <p>Loading project....</p>}
  if (loading) {
    return <p className="text-font-banner text-2xl font-bold text-center">Loading project....</p>
  }

  return (
     <div className=" scroll-mt-16 py-20 page-container1">
        <h2 className="text-3xl mb-16 text-center">Feature Project</h2>

        {error &&  <p className="text-red-500 text-center font-bold text-2xl">{error}</p> }

        <div className="flex flex-wrap">
            {projects.map((project) => (

              <CardImage key={project.id} project={project}/>

            ))}
        </div>

    </div>
  )
}
