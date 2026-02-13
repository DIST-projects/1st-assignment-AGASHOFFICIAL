

import xmlrpc.client

# Replace with your EC2 public IP
server = xmlrpc.client.ServerProxy("http://16.171.116.254:8000")

print(server.add_student("CS101", "Arjun", 82))
print("Student Details:", server.get_student("CS101"))
print("Grade:", server.calculate_grade("CS101"))
