TRAINING MANAGEMENT SYSTEM (TMS)
Phase 0 - Core Data and Algorithm Routines


Features Implemented:


1. Learner Search
   - Search for a learner using their unique ID
   - Algorithm : Binary Search
   - Data Structure : ArrayList<Learner>
   - Time Complexity : O(log n)
   - Space Complexity : O(1)

2. Leaderboard Sorting
   - Sort learners based on their marks
   - Algorithm : Bubble Sort
   - Time Complexity : O(n square) worst case

3. Attendance Roster Sorting
   - Sort learners alphabetically by name
   - Algorithm : Insertion Sort
   - Time Complexity : O(n square) worst case

4. Duplicate Enrollment Detection
   - Identifies duplicate learner IDs
   - Uses HashSet 
   - Time complexity - O(n square) worst case


5. Unique Learner Roster
   - Removes duplicate learner entries
   - Preserves the original insertion order


