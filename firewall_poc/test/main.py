import requests
import random
import time
import matplotlib.pyplot as plt

url = "http://localhost:8080/test1/"

ip_list = list(range(10))

all_requests = []
valid_responses = []

epochs = 50
for sleep_time in range(1, 20):
    print(sleep_time)
    time.sleep(1)
    ip_rsp = {ip : [] for ip in ip_list}
    start_time = time.time()
    for epoch in range(epochs):
        for ip in ip_list:
            response = requests.get(url=url + str(ip))
            ip_rsp[ip].append(response.status_code)
        time.sleep(0.00001 / sleep_time)
    end_time = time.time()

    time_span = end_time - start_time

    # 计算平均请求量
    all_request = 0
    for ip in ip_rsp:
        all_request += len(ip_rsp[ip])
    all_request /= time_span

    # 计算有效负载
    valid_response = 0
    for ip in ip_rsp:
        valid_response += sum([1 if val == 200 else 0 for val in ip_rsp[ip]])
    valid_response /= time_span

    all_requests.append(all_request)
    valid_responses.append(valid_response)

plt.scatter(all_requests, valid_responses)
plt.show()

print(ip_rsp)