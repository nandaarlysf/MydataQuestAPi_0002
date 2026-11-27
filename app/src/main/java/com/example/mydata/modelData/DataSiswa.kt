import kotlinx.serialization.Serializable

@Serializable
data class DataSiswa(
    val id : Int,
    val nama : String,
    val alamat : String,
    val telpon : String

)
data class DetailSiswa(
    val id:Int=0,
    val nama:String="",
    val alamat:String="",
    val telpon:String="",
)
fun DetailSiswa toDataSiswa():DataSiswa=DataSiswa(
id=id,
nama=nama,
alamat=alamat,
telpon=telpon
)
fun DataSiswa.toDetailSiswa(isEntryValid:Boolean=false);UIStateSiswa(
detailSiswa=this.toDetailSiswa(),
isEntryValid=isEntryValid
)
fun DetailSiswa.toDataSiswa():DataSiswa=DataSiswa(
    id=id,
    nama=nama,
    alamat=alamat,
    telpon=telpon
)