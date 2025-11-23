package paba.project.sportnews

import android.os.Parcel
import android.os.Parcelable

data class pertandingan(
    var idPertandingan : String?,
    var kategori: String?,
    var namateam1: String?,
    var namateam2: String?,
    var scoreteam1: String?,
    var scoreteam2: String?,
    var tanggal: String?
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(idPertandingan)
        parcel.writeString(kategori)
        parcel.writeString(namateam1)
        parcel.writeString(namateam2)
        parcel.writeString(scoreteam1)
        parcel.writeString(scoreteam2)
        parcel.writeString(tanggal)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<pertandingan> {
        override fun createFromParcel(parcel: Parcel): pertandingan {
            return pertandingan(parcel)
        }

        override fun newArray(size: Int): Array<pertandingan?> {
            return arrayOfNulls(size)
        }
    }
}