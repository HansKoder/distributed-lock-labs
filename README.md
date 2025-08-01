# Lab distributed lock using zookeeper

## Description
The classic issue in concurrency is race conditions when a resource is shared for updating, without locking the access the value could be wrong, for example, a count variable, which has some threads increment this count variable, at the end, the outcome is not correct, this issue is fixed using synchornized, lock, etc <br>

The main idea with this lab, is about implement basic scenario using microservices, in this, the resource shared is redis, which has a count, two instances try to increment, without using zookeeper with distributed-lock the outcome will be wrong.

## Zookeeper

- Open terminal
- Located in the following folder `\zookeper`
- Execute this command
```bash
docker-compose -f docker-compose-zookeper.yml up -d
```


## Redis

- Open terminal
- Located in the following folder `\redis`
- Execute this command
```bash
docker-compose -f docker-compose-redis.yml up -d
```


## Instances 

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=9001"
```

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=9002"
```

## Test

- Should have redis running and instances up.
- Using a client http like bruno.
- Import the collection
- Execute request ServiceA and ServiceB
- Execute these command for accesing redis-cli

```bash
docker exec -it redis-redis-1 redis-cli
```

- Execute these command for getting the count

```bash
get counter
```



