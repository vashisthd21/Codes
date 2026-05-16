#!/bin/bash
DEPLOYMENT_NAME=$1
CONTAINER_NAME=$2
NAMESPACE=$3
CONFIG_MAP=$4
GIT_BRANCH_PATTERN=$(echo $GIT_BRANCH| sed 's:/:\\\/:g')
IMAGENAME="$registryUrl\\/$DOCKER_REGISTRY\\/$GIT_BRANCH_PATTERN\\/$DOCKER_IMAGE"


sed -i "s/IMAGENAME/$IMAGENAME/g; s/SERVICENAME/$DEPLOYMENT_NAME/g; s/CONTAINERNAME/$CONTAINER_NAME/g; s/CONFIGMAP/$CONFIG_MAP/g;" aks_deployment/deployment.yaml
docker cp aks_deployment/deployment.yaml aks_carx_edm:/app/deployment.yaml
docker cp aks_deployment/$CONFIG_MAP.yaml aks_carx_edm:/app/config_map.yaml
docker exec aks_carx_edm /bin/bash -c "kubectl apply -f config_map.yaml -n $NAMESPACE"
docker exec aks_carx_edm /bin/bash -c "kubectl apply -f deployment.yaml -n $NAMESPACE"


docker stop aks_carx_edm && docker rm aks_carx_edm
