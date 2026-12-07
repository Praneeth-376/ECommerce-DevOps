terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 4.0"
    }
  }
}

provider "docker" {
  host = "unix:///var/run/docker.sock"
}

data "docker_image" "ecommerce" {
  name = "praneeth760/ecommerce:1.0"
}

resource "docker_network" "ecommerce_network" {
  name = "terraform-ecommerce-network"
}

resource "docker_container" "ec2_simulation" {
  name  = "ecommerce-ec2-simulation"
  image = data.docker_image.ecommerce.id

  ports {
    internal = 8080
    external = 8084
    ip       = "127.0.0.1"
  }

  networks_advanced {
    name = docker_network.ecommerce_network.name
  }

  restart = "unless-stopped"
}

output "instance_id" {
  value = docker_container.ec2_simulation.id
}

output "instance_name" {
  value = docker_container.ec2_simulation.name
}

output "application_url" {
  value = "http://localhost:8084"
}
