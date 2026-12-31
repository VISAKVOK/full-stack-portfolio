import { Badge } from "@/components/ui/badge"
import { Button } from "@/components/ui/button"
import {
  Card,
  CardAction,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";


export interface Project {
    id: number;
    imageURL: string;
    projectName: string;
    description: string;
    teachStack: string[];
    githubURL: string;
}

interface ProjectCardProps {
    project : Project;
}

export function CardImage({project}: ProjectCardProps) {
  return (
    <Card className="relative mx-auto w-full max-w-sm pt-0">
      <div className="absolute inset-0 z-30 aspect-video" />
      <img
        src={project.imageURL}
        alt={project.projectName}
        className="relative z-20 aspect-video w-full object-top object-cover brightness-100  "
      />
      <CardHeader className="flex flex-wrap">
        
        <CardTitle className="text-lg font-medium text-font-banner w-full">{project.projectName}</CardTitle>
        <CardDescription className="col-span-full text-md text-font-banner line-clamp-3">
            {project.description}
        </CardDescription>


        <CardAction>

             <section className="flex flex-wrap gap-1.5 mt-2  ">

                {project.teachStack.map((technology, index) => (
                    <Badge className="text-font-banner h-6" key={index} variant="secondary">{technology}</Badge>

                ))}

            </section> 
          
        </CardAction>   
      </CardHeader>
      <CardFooter>
        
        <Button className="w-full bg-button text-lg" asChild>
          <a href={project.githubURL} target="_blank" rel="noopener noreferrer" >
            View Project
          </a>
        </Button>
      </CardFooter>

      
    </Card>
  )
}
