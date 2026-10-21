class Graph {
	public :
	int numVertices, numEdges;
	int adjMatrix[20][20];
	void print();
	void insertVertex(int num_edges, int existingVertices[20]);
	void insertEdge(int source, int destination);
	void deleteVertex(int del_vertex);
	void deleteEdge(int source, int destination);
};
void Graph::print() {
	// write your code here...
	if(numVertices==0){
		cout<<"Graph is empty.\n";
		return;
	}
	for(int i=1;i<=numVertices;i++){
		for(int j=1;j<=numVertices;j++){
			cout<<adjMatrix[i][j]<<"\t";
		}
		cout<<"\n";
	}
}
void Graph::insertVertex(int num_edges, int existingVertices[20]) {
	// write your code here...
	numVertices++;
	for(int i=1;i<=numVertices;i++){
		adjMatrix[i][numVertices]=0;
		adjMatrix[numVertices][i]=0;
	}
	for(int i=1;i<=num_edges;i++){
		if(existingVertices[i]>0 && existingVertices[i]<=numVertices){
			adjMatrix[numVertices][existingVertices[i]]=1;
			adjMatrix[existingVertices[i]][numVertices]=1;
		}
		else{
			cout<<"Invalid vertex.\n";
		}
	}
}
void Graph::insertEdge(int source, int destination) {
	// write your code here...
	if(source>0 && destination>0 && source<=numVertices && destination<=numVertices){
		if(adjMatrix[source][destination]==1){
			cout<<"Edge already exists.\n";
			return;
		}
		adjMatrix[source][destination]=1;
		adjMatrix[destination][source]=1;
	}
	else{
		cout<<"Invalid vertex.\n";
	}
}
void Graph::deleteVertex(int del_vertex) {
	// write your code here...
	if(numVertices==0){
		cout<<"Graph is empty.\n";
		return;
	}
	if(del_vertex<=0 || del_vertex>numVertices){
		cout<<"Invalid vertex.\n";
		return;
	}
	for(int i=del_vertex;i<=numVertices-1;i++){
		for(int k=1;k<=numVertices;k++){
			adjMatrix[k][i]=adjMatrix[k][i+1];
		}
	}
	for(int i=del_vertex;i<=numVertices-1;i++){
		for(int k=1;k<=numVertices;i++){
			adjMatrix[i][k]=adjMatrix[i+1][k];
		}
	}
	numVertices--;
}
void Graph::deleteEdge(int source, int destination) {
	// write your code here...
	if(source>0 && destination>0 && source<=numVertices && destination<=numVertices){
		if(adjMatrix[source][destination]==0){
			cout<<"Edge does not exist.\n";
			return;
		}
		adjMatrix[source][destination]=0;
		adjMatrix[destination][source]=0;
	}
	else{
		cout<<"Invalid vertex.\n";
	}
}