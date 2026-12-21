def can_fulfil_order(stock, quantity):
    return stock >= quantity  
    # comaprison operator error Fix: Changed stock <= quantity to stock >= quantity
if __name__ == "__main__":
    print("Can fulfil order:", can_fulfil_order(20, 5))
