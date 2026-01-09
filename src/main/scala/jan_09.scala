object jan_09 {
  def main(args: Array[String]): Unit = {
   /* val arr =Array(10, 20, 30, 40, 50, 60);

    print(arr.length)*/


    val list=List(10,30,60,65,772,6473)
    println(list.length)
    for(i <- 0 to list.length-1) {
      println(list(i))
    }
      val tup= Tuple1(23,50.76,true,"raji")

      tup.productIterator.foreach(println)

  }
}
