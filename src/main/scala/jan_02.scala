object jan_02 {

  def main(args: Array[String]): Unit = {

for( i <- 1 to 5){
    if(i%2!=0) {
      for (j <- 1 to i) {
    print("*")
      }
      println()
      }

    }
    val n = 5
  var num=1
    for (i <- 1 to n) {
      for (j <- 1 to i) {
        if (j % 2 != 0) {
          print(num)
        num+=2
        } else {
          print("_")
        }
      }
      println()
    }

    for (i <- 1 to n) {
      var ch = ('A' + i - 1).toChar
      if (i % 2 == 0) ch = ch.toLower

      for (_ <- 1 to i) print(ch + " ")
      println()
    }


    for(i<-5 to 1 by -1){
      for(j<- 1 to i){
        print("* ")
      }
      println()
    }

    for(i<- 1 to n){

      for(j<- 1 to n-i){
        print(" ")
      }

      for(k<- 1 to 2*i -1){
        print("*")
      }

      println()

    }

}

}
