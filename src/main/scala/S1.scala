import org.apache.spark.SparkContext



object S1 {
  def main(args:Array[String]):Unit={

    val sc = new SparkContext("local[*]","create_sc")

    //val num = Array("Hadoop","spark","hive","spark","hadoop","scala","spark")
    val rdd = sc.parallelize(Array("Hadoop","spark","Hive","spark","Hadoop","scala","spark"))
    val flrdd = rdd.flatMap(x => x.split(" "))
    val mprdd = flrdd.map(x =>(x,1))
    val filt = mprdd.reduceByKey((x,y)=> x+y)
    val srt = filt.sortByKey(ascending = true)
    val result = srt.collect()
    result.foreach(println)
    //val redkrdd = mprdd.reduceByKey((x,y) => x+y)

    // redkrdd.collect()
    sc.stop()

  }

}