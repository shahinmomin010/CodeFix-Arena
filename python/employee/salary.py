def net_salary(basic, deduction):
    print("Solved The Problem :- ")
    return basic - deduction  # Intentional bug: deduction should be subtracted.

if __name__ == "__main__":
    print("Net salary:", net_salary(30000, 2500))
