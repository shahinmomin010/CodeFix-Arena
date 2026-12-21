def average(marks):
    total = sum(marks)
    return total / len(marks)
  # Intentional bug: adds one to the average.
  # An unnecessary + 1 operation was added to the return statement. 

if __name__ == "__main__":
    print("Average:", average([80, 90, 70]))
