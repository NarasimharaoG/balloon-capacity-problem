# 🎈 Balloon Capacity Problem

## 📌 Problem Statement
A flying balloon has a maximum capacity of 200 kg.  
Given weights of people in order, determine how many people can enter the balloon without exceeding the capacity.

---

## 💡 Approach
- Start with total weight = 0
- Iterate through each person
- Before adding:
  - Check if total + weight > 200
  - If yes → stop
  - Else → add and increase count

---

## ✅ Example

### Input:
6  
55 45 65 70 45 67  

### Output:
3  

---

## 🚀 Key Concept
✔ Greedy Approach  
✔ Check before adding  

---

## 🛠 Language
Java
