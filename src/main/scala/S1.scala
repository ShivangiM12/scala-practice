import org.apache.spark.SparkContext



object S1 {
  def main(args:Array[String]):Unit={

    val sc = new SparkContext("local[*]","create_sc")

    //val num = Array("Hadoop","spark","hive","spark","hadoop","scala","spark")
    val rdd = sc.parallelize(Array("Hadoop","spark","Hive","spark","Hadoop","scala","spark","Spark","RDD","TextDocument"))
    val filterdd = rdd.flatMap(x => x.split(" "))
    val rdd1 = filterdd.map(x =>(x,1))
    val filter = rdd1.reduceByKey((x,y)=> x+y)
    val srt = filter.sortByKey(ascending = true)
    val result = srt.collect()
    result.foreach(println)
    //val redkrdd = mprdd.reduceByKey((x,y) => x+y)

    // redkrdd.collect()
    sc.stop()

  }

}