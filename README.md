# Distributed databases homework

## 1. Попередні вимоги
- Встановлено Docker

## 2. Підготовка
### Запуск бек-енду
```bash
docker compose up --build
```

### Збираємо клієнт
```bash
cd client
./mvnw clean package
```

### Запуск клієнту
```bash
$ java -jar target/hw1-client-0.0.1-SNAPSHOT.jar <counter-type> <parallel-clients> <requests-per-client>
```
`counter-type` - тип лічильника. Може приймати одне із значень:  
    - `hazelcast/distributed-map`
    - `hazelcast/pessimistic-lock`
    - `hazelcast/optimistic-lock`
    - `hazelcast/atomic-long`

Приклад виклику:
```bash
$ java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/distributed-map 2 10000
```

### Завдання
Зведена таблиця результатів виконання знаходиться в кінці документу.

#### Завдання 4 (distributed map)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/distributed-map 10 10000
```

#### Завдання 5 (pessimistic locking)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/pessimistic-lock 10 10000
```

#### Завдання 6 (optimistic locking)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/optimistic-lock 10 10000
```

#### Завдання 7.1 (pessimistic locking + зупинка однієї з нод)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/pessimistic-lock 10 10000
# з іншого терміналу
docker pause <node id>
```

#### Завдання 7.2 (optimistic locking + зупинка однієї з нод)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/optimistic-lock 10 10000
# з іншого терміналу
docker pause <node id>
```

#### Завдання 8 (atomic long)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/atomic-long 10 10000
```

#### Завдання 9 (atomic long + зупинка лідера)
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar hazelcast/atomic-long 10 10000
# з іншого терміналу
docker pause <leader node id>
```

#### Завдання 10
Аналогічне завданню 8, оскільки за виключенням реалізації контролерів, серверна частина ідентична в HW1 і HW3

### Результати виконання
| Завдання | Тип лічильника                        | Кількість клієнтів | Кількість запитів на клієнт   | Кінцеве значення  | Час виконання, сек    | Пропускна здатність, запитів/сек    |
| --- | ------------                          | ---------          | -------------                 | -------------     | -------------         | -------------                       | 
| 4 | hazelcast/distributed-map             | 10                  | 10000                         | 25842             | 22.477                   | 4449.00                             |
| 5 | hazelcast/pessimistic-lock             | 10                  | 10000                         | 100000             | 108.457                   | 922.03                             |
| 6 | hazelcast/optimistic-lock             | 10                  | 10000                         | 100000             | 45.942                   | 2176.66                             |
| 7.1 | hazelcast/pessimistic-lock + node kill             | 10                  | 10000                         | 99999             | 185.492                   | 539.11                             |
| 7.2 | hazelcast/optimistic-lock + node kill             | 10                  | 10000                         | 99999             | 107.125                   | 933.49                             |
| 8 | hazelcast/atomic-long             | 10                  | 10000                         | 100000             | 23.740                   | 4212.21                             |
| 9.1 | hazelcast/atomic-long             | 10                  | 10000                         | 99994             | 97.080                   | 1030.08                             | 
| 9.2 | hazelcast/atomic-long (redo-operation)             | 10                  | 10000                         | 100002             | 92.782                   | 1077.79                             |


Додано логи одного з інстансів hazelcast під час виконання завдання 9 (`task-9-instance.log` і `task-9-redo-operation.log`)