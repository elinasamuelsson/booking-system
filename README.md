# hur projektet startas

Första gången projektet körs räcker det att gå in i projektmappen i terminalen och köra kommandot "docker compose up".

"docker compose" använder projekets compose.yaml-fil som mall för hur tjänsterna ska byggas och startas. De tjänster som inte redan finns skapas.

"up" startar de tjänster som finns definierade i compose.yaml.

Har projektet körts på enheten tidigare, och kod har ändrats kan man lägga till "--build" på slutet av kommandot för att försäkra sig att de ändrade tjänsterna byggs om före uppstart.

Man kan också lägga till "-d" på slutet av kommandot för att köra uppstarten i bakgrunden.

# vilka miljövariabler som behövs

Det finns en mall för miljövariabler i projektet. Utifrån denna kan man skapa en riktig .env-fil. Denna mall heter .env.example.

Totalt behövs fem miljövariabler:

- DB_NAME som ger ett namn till databasen.
- DB_USER som är användarnamnet till databasen.
- DB_PASSWORD som är lösenordet till databasen.

- DB_PORT som bestämmer vilken port databasen ligger på.
- DB_HOST som berättar för Spring Boot-API:et på vilken adress databasen finns i Docker-nätverket.

DB_NAME, DB_USER, och DB_PASSWORD bör ändras för att anpassa databasen till den nya enhetens miljö.

DB_HOST används inte alls om projektet startas genom Docker Compose, eftersom API:erna då får sin host-address direkt genom compose.yaml. Istället används denna variabel om API:et startas som en separat, egen tjänst och DB_HOST behöver då inte ändras från localhost så länge det ska köras lokalt på den nya enheten.

DB_PORT är PostgreSQLs default-port och behöver bara ändras om det krockar med andra tjänster på den nya enheten.

# hur databasen startas

Databasen startas i samband med att hela projektet startas. I compose.yaml finns en koppling till filen init.sql i projektets /database-mapp. Denna fil låter Docker veta att när databasen skapats och startats för första gången ska Docker skapa en bookings-tabell med specifierade kolumner och regler för dessa.

# hur minst tre backend-instanser startas

I compose.yaml ligger alla tre API-instanser inlagda som tjänster vilket innebär att även dessa startas tillsammans under docker compose-processen.

Varje instans har en egen sektion under services som bestämmer dess namn, och som ser till att varje instans har tillgång till miljövariablerna för koppling till databasen, och kopplar till Dockerfile som använder projektets backend-filer för att bygga upp en enskild instans.

Eftersom tre separata API-instanser är inlagda i compose.yaml kommer tre API-instanser skapas och startas.

# vilken adress API:et nås genom

API:et nås genom http://localhost:8080. Själva API-instanserna använder port 3000 internt, men Nginx är den tjänst som publikt lyssnar efter förfrågningar och fördelar dem till de aktiva API-instanserna. Nginx är inställd att lyssna på port 8080, vilket är anledningen till att förfrågningar istället skickas dit.

# hur GET /instance kan användas för att testa load balancing

Varje gång en GET-förfrågan skickas till API:et kommer Nginx fördela förfrågan till ett API baserat på de regler som ställs in i filen nginx.conf. I detta projekt har inga regler ställts in, vilket gör att Nginx använder sina default förinställningar och fördelar förfrågningar enligt Round Robin-principen.

Varje ny förfrågan kommer i ordning skickas till det först API:et, sedan det andra, och sist det tredje. Därefter skickas nästa förfrågan igen till det första API:et.

Varje separat GET-förfrågan till http://localhost:8080/api/instance kommer att skicka tillbaka det instansnamn som hanterat hämtningen. Om man skickar upprepade förfrågningar kommer svaret cirkulera från api1 till api2 till api3 och sedan tillbaka igen, vilket visar att Nginx gör sitt jobb korrekt.

# hur en backend-instans kan stoppas för att testa att systemet fortsätter fungera

Man kan genom terminalkommandot "docker compose stop \_\_\_" stoppa enskilda tjänster. "docker compose stop api1" stoppar api1 men lämnar övriga tjänster igång. När Nginx upptäcker att api1 blir otillgängligt kommer Nginx enbart att fördela förfrågningar mellan api2 och 3. Nginx markerar api1 som tillfälligt otillgängligt och återkommer senare för att åter försöka skicka förfrågningar till api1. Om api1 startats upp på nytt kommer den återta sin plats i rotationen och ta emot förfrågningar igen. Misslyckas förfrågningen igen markeras api1 igen som tillfälligt otillgängligt och förfrågningarna fördelas igen mellan api2 och 3.
