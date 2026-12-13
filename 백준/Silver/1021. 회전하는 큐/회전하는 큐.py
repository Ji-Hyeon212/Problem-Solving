from collections import deque

N, M = map(int, input().split())
targets = list(map(int, input().split()))

q = deque(range(1, N + 1))
answer = 0

for target in targets:
    idx = q.index(target)

    left = idx
    right = len(q) - idx

    if left <= right:
        q.rotate(-left)
        answer += left
    else:
        q.rotate(right)
        answer += right

    q.popleft()

print(answer)