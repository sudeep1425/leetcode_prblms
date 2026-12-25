class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        n = min(n,6)
        curr = {(1<<n)-1}
        even = sum(1<<i for i in range(1,n,2))
        odd = sum(1<<i for i in range(0,n,2))
        third = sum(1<<i for i in range(0,n,3))
        all = (1<<n)-1
        for _ in range(presses):
            next_states = set()
            for state in curr :
                next_states.add(state ^ all)
                next_states.add(state ^ even)
                next_states.add(state ^ odd)
                next_states.add(state^third)
            curr = next_states
        return len(curr)