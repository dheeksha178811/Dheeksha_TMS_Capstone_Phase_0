import java.util.*;

public class CapstonePhase0 {
    
    record Learner(int id,String name,String batch,int marks){}

    // PROBLEM 1
    static Learner findLearnerById(List<Learner> sortedList,int targetId){
        Learner searchedFor=null;
        int left=0;
        int right=sortedList.size()-1;
        while(left<=right){
            int mid=(left+right)/2;

            if(sortedList.get(mid).id()==targetId){
                System.out.println("Found at Index : "+ mid );
                searchedFor=sortedList.get(mid);
                return searchedFor;
            }
            else if(sortedList.get(mid).id()<targetId){
                left=mid+1;
            }else if(sortedList.get(mid).id()>targetId){
                right=mid-1;
            }
        }
        System.out.println("Not Found");
        return searchedFor;
        
    }

    //Initial sorting used by Problem 1
    static List<Learner> sortById(List<Learner> records){
        List<Learner> sortedList=new ArrayList<>(records);
        int n=sortedList.size();
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(sortedList.get(j).id()>sortedList.get(j+1).id()){
                    Learner temp=sortedList.get(j);
                    sortedList.set(j,sortedList.get(j+1));
                    sortedList.set(j+1,temp);
                }
            }
        }
        return sortedList;
    }


    //PROBLEM 2
    static List<Learner> sortLeaderboard(List<Learner> learners){
        List<Learner> learnersDescByMarks=new ArrayList<>(learners);
        int n=learnersDescByMarks.size();
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(learnersDescByMarks.get(j).marks()<learnersDescByMarks.get(j+1).marks()){
                    Learner temp=learnersDescByMarks.get(j);
                    learnersDescByMarks.set(j,learnersDescByMarks.get(j+1));
                    learnersDescByMarks.set(j+1,temp);
                }
            }
        }
        return learnersDescByMarks;
    }

    // PROBLEM 3
    static List<Learner> sortByName(List<Learner> learners){
        List<Learner> learnersAscByName=new ArrayList<>(learners);
        int n=learnersAscByName.size();
        for(int i=1;i<n;i++){
            Learner key=learnersAscByName.get(i);
            int j=i-1;
            while(j>=0 && learnersAscByName.get(j).name.compareToIgnoreCase(key.name())>0){
                learnersAscByName.set(j+1,learnersAscByName.get(j));
                j--;
            }
            learnersAscByName.set(j+1,key);
        }
        return learnersAscByName;
    }


    //PROBLEM 4
    static List findDuplicateIds(List<Learner> records){
        List<Integer> list=new ArrayList<>();
        Set<Integer> set =new HashSet<>();
        for(Learner l:records){
            if(set.contains(l.id())){
                list.add(l.id());
            }else{
                set.add(l.id());
            }
        }
        return list;
    }

    //PROBLEM 5
    static List<Learner> removeDuplicates(List<Learner> records){
        List<Learner> list=new ArrayList<>();
        Set<Integer> set=new HashSet<>();
        for(Learner l:records){
            if(set.add(l.id())){
                list.add(l);
            }
        }
        return list;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        List<Learner> records = List.of(
    new Learner(104, "Anu",    "WD-E1", 82),
    new Learner(101, "Ravi",   "WD-M1", 91),
    new Learner(107, "Meena",  "WD-E1", 82),
    new Learner(102, "John",   "CL-E1", 75),
    new Learner(104, "Anu",    "WD-E1", 82), 
    new Learner(105, "Sara",   "WD-M1", 91),
    new Learner(103, "Kiran",  "CL-E1", 88),
    new Learner(107, "Meena",  "WD-E1", 82)  
    );
    
    System.out.println("Initial sort by ID");
    List<Learner> list=sortById(records);
    for(Learner learner:list){
        System.out.println(learner);
    }
    System.out.println();

    //PROBLEM 1
    System.out.println("Enter the Learner ID to search for : ");
    int targetID=sc.nextInt();
    Learner learnerSearchedFor=findLearnerById(list,targetID);
    System.out.println(learnerSearchedFor);
    System.out.println();

    //PROBLEM 2
    System.out.println("Descending order by Marks");
    List<Learner> sortedMarksWise=sortLeaderboard(records);
    int rank=1;
    for(Learner learner:sortedMarksWise){
        System.out.println("Rank : " + rank + " " + learner);
        rank++;
    }
    System.out.println();

    //PROBLEM 3
    System.out.println("Ascending order by name");
    List<Learner> sortedNameWise=sortByName(records);
    for(Learner learner:sortedNameWise){
        System.out.println(learner);
    }
    System.out.println();

    //Problem 4
    System.out.println("Duplicates:");
    List<Integer> dups=findDuplicateIds(records);
    System.out.println(dups);
    System.out.println();

    //Problem 5
    System.out.println("After removing Duplicates");
    List<Learner> afterDups=removeDuplicates(records);
    for(Learner l:afterDups){ 
        System.out.println(l);
    }


    sc.close();
    }
}
