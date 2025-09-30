#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int n;
    if (!(cin >> n)) return 0;
    vector<long long> nums(n);
    for (int i = 0; i < n; ++i) cin >> nums[i];

    int k;
    cin >> k;

    // Step 1: Frequency map
    unordered_map<long long,int> freq;
    freq.reserve(n * 2);
    for (auto x : nums) freq[x]++;

    // Step 2: Find max frequency
    int maxf = 0;
    for (auto &p : freq) maxf = max(maxf, p.second);

    // Step 3: Buckets indexed by frequency.
    // To keep deterministic (and sample-like) ordering for equal freq,
    // we'll push unique elements into buckets in the order they first appear.
    vector<vector<long long>> buckets(maxf + 1);
    unordered_set<long long> seen;
    seen.reserve(freq.size() * 2);
    for (auto x : nums) {
        if (seen.insert(x).second) {         // first time we see this value
            buckets[freq[x]].push_back(x);
        }
    }

    // Step 4: Collect top-k from highest frequency to lowest
    vector<long long> result;
    result.reserve(k);
    for (int f = maxf; f >= 1 && (int)result.size() < k; --f) {
        for (auto val : buckets[f]) {
            result.push_back(val);
            if ((int)result.size() == k) break;
        }
    }

    // Output
    for (size_t i = 0; i < result.size(); ++i) {
        if (i) cout << ' ';
        cout << result[i];
    }
    cout << '\n';
    return 0;
}
