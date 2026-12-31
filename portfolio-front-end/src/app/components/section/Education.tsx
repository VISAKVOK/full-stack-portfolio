"use client"

import { CardContent, CardDescription, CardFooter, CardHeader, CardTitle } from "@/components/ui/card";
import { GraduationCap } from "lucide-react";
import { useEffect, useState } from "react";

interface Education {

    id : number;
    schoolName: string;
    major : string;
    yearStudy: string;
    description: string;

  }


export default function Education() {

  const [educations, setEducations] = useState<Education[]>([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);


  useEffect(() => {
    async function getEducation() {

      try {
          // const response = await fetch("http://localhost:8080/api/v1/education");
          const response = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/education`);

          if(!response.ok){

            throw new Error("Failed to fetch Education!");
          }

          const data = await response.json();

          setEducations(data);
      } catch (error) {
          console.error(error);
          setError("Could not load educations!");
      } finally {
        setLoading(false);
      }
      
    } 

    getEducation();
  }, []);
    

  if (error) {
    return (
      <p className="text-red-500 text-2xl font-bold text-center">
        {error}
      </p>
    );
  }

  // Loading state
  if (loading) {
    return (
      <p className="text-font-banner text-2xl font-bold text-center">
        Loading Education...
      </p>
    );
  }


  return (

     <div  className=" scroll-mt-16 py-20 flex flex-col gap-7 page-container w-4xl ">
        
        <h2 className="text-3xl mb-16 text-center">Education</h2>

        {educations.map((education) => (
                <section key={education.id} className="transition-alL duration-300 hover:-translate-y-1 hover:border-button
                  hover:shadow-lg border-2 p-8 rounded-xl">


                  <CardHeader> 
                    <div className="flex gap-4 ">
                      <div>
                        <GraduationCap size={56} className="text-button rounded-md border-2 p-2.5"/>
                      </div>
                      <div className="flex">
                        <div className="flex flex-col gap-0.5">
                            <CardTitle className="text-2xl">{education.schoolName}</CardTitle>
                            <CardDescription >{education.major}</CardDescription>
                            
                        </div>
                        
                      </div>
                      <div className="flex ml-auto justify-end">
                          <CardDescription>{education.yearStudy}</CardDescription>
                                
                      </div>
                    </div>
                  </CardHeader>
                  <hr className="border my-3"/>
                  <CardContent>
                  <p className="text-muted-foreground leading-relaxed">
                      {education.description}
                  </p>
            </CardContent>
        </section>
        ))}
    </div>
  )
}

