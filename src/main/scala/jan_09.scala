import org.apache.spark.SparkContext

object jan_09 {
  def main(args: Array[String]): Unit = {
    /* val arr =Array(10, 20, 30, 40, 50, 60);

    print(arr.length)*/


    /*
    val list=List(10,30,60,65,772,6473)
    println(list.length)
    for(i <- 0 to list.length-1) {
      println(list(i))
    }
      val tup= Tuple1(23,50.76,true,"raji")

      tup.productIterator.foreach(println)
*/
/*
    def sum(a: Int, b: Int): Int = {
      val c = a + b
     c

    }

    sum(3, 5)

*/
val sc=new SparkContext("local[4]","spark-program")

    val rdd1=sc.textFile("C:/Users/GANI/Desktop/doc_for_rdd.txt")

    val rdd2=rdd1.flatMap(x=>x.split(" "))

    val rdd3=rdd2.map(x=>(x,1))

    val rdd4=rdd3.reduceByKey((x,y)=>x+y)

    val rdd5=rdd4.collect()

    rdd5.foreach(println)



    scala.io.StdIn.readInt()
  }
}
