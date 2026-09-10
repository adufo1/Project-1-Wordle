package com.example.wordme

object FourLetterWordList {

    // Common 4-letter words
    private val fourLetterWords =
        "Area,Army,Baby,Back,Ball,Band,Bank,Base,Bath,Bear,Beat,Bell,Bird,Blue,Boat,Body,Bone,Book,Boot,Bowl," +
                "Cake,Call,Calm,Camp,Card,Care,Case,Cash,Cell,City,Club,Coal,Coat,Code,Cold,Cook,Cool,Copy,Core,Corn," +
                "Cost,Crew,Crop,Dark,Data,Date,Dawn,Deal,Dear,Debt,Deep,Desk,Dish,Door,Dose,Draw,Drop,Drug,Duck,Dust," +
                "Duty,Earn,East,Edge,Exit,Face,Fact,Fair,Fall,Farm,Fast,Fear,Feed,File,Film,Find,Fine,Fire,Firm,Fish," +
                "Flat,Flow,Fold,Folk,Food,Foot,Form,Four,Free,Frog,Fuel,Fund,Gain,Game,Gate,Gear,Gift,Girl,Goal,Goat," +
                "Gold,Golf,Gray,Grow,Hair,Half,Hall,Hand,Hard,Harm,Hate,Head,Heat,Help,Herb,Hero,High,Hill,Hold,Hole," +
                "Home,Hope,Horn,Host,Hour,Huge,Hunt,Idea,Inch,Iron,Item,Jail,Jazz,Join,Joke,Jump,Jury,Kick,Kind,King," +
                "Kiss,Knee,Lack,Lady,Lake,Lamp,Land,Lane,Last,Late,Leaf,Lend,Life,Lift,Line,Link,List,Load,Loan,Lock," +
                "Look,Lord,Lose,Loss,Loud,Love,Luck,Lung,Mail,Main,Make,Male,Mall,Mark,Mass,Meal,Meat,Meet,Melt,Menu," +
                "Mile,Milk,Mind,Mine,Mode,Mood,Moon,Move,Name,Navy,Neat,Neck,Need,News,Nice,Nine,Nose,Note,Open,Oral," +
                "Pace,Pack,Page,Pain,Pair,Palm,Park,Part,Pass,Past,Path,Peak,Pick,Pile,Pink,Pipe,Plan,Play,Plot,Poem," +
                "Poet,Pole,Poll,Pool,Poor,Port,Pose,Post,Pour,Pray,Pull,Pure,Push,Race,Rail,Rain,Rank,Rare,Rate,Read," +
                "Real,Rent,Rest,Rice,Rich,Ride,Ring,Rise,Risk,Road,Rock,Role,Roll,Roof,Room,Root,Rope,Rose,Rule,Rush," +
                "Safe,Sail,Sale,Salt,Sand,Save,Seat,Seed,Seek,Self,Sell,Send,Ship,Shoe,Shop,Shot,Show,Sick,Side,Sign," +
                "Silk,Sing,Sink,Site,Size,Skin,Slip,Slow,Snow,Soft,Soil,Sole,Song,Sort,Soul,Soup,Spot,Star,Stay,Step," +
                "Stop,Suit,Take,Tale,Talk,Tall,Tank,Tape,Task,Team,Tear,Tell,Term,Test,Text,Thin,Tide,Tile,Time,Tiny," +
                "Tone,Tool,Tour,Town,Tree,Trip,True,Tube,Tune,Turn,Twin,Type,Unit,Urge,User,Vast,Vice,View,Vote,Wage," +
                "Wait,Wake,Walk,Wall,Ward,Warm,Wash,Wave,Weak,Wear,Week,West,Wide,Wife,Wild,Wind,Wine,Wing,Wire,Wise," +
                "Wish,Wood,Word,Work,Yard,Year,Zero,Zone"

    // Returns a list of four letter words as a list
    fun getAllFourLetterWords(): List<String> {
        return fourLetterWords.split(",")
    }

    // Returns a random four letter word from the list in all caps
    fun getRandomFourLetterWord(): String {
        val allWords = getAllFourLetterWords()
        val randomNumber = allWords.indices.shuffled().last()
        return allWords[randomNumber].uppercase()
    }
}