java \
	-Dspring.datasource.password=$1 \
	"-Dmigration.carp-maps-ws.port=8080" \
	"-Drest.client.base.url=http://localhost:8081" \
	"-Duser.id=125a69ec-5a3e-43a2-91b7-ed8d26532ee6" \
	"-Duser.secret=5d0e169f-2f07-4ac6-a533-29d89dc9b389-5d0e169f-2f07-4ac6-a533-29d89dc9b389" \
	-jar target/carp-vtt-migration-0.0.1.jar
