package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelReader {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    public static int A(@NonNull Parcel parcel, int i11) {
        return (i11 & (-65536)) != -65536 ? (char) (i11 >> 16) : parcel.readInt();
    }

    public static void B(@NonNull Parcel parcel, int i11) {
        parcel.setDataPosition(parcel.dataPosition() + A(parcel, i11));
    }

    public static int C(@NonNull Parcel parcel) {
        int iU = u(parcel);
        int iA = A(parcel, iU);
        int iM = m(iU);
        int iDataPosition = parcel.dataPosition();
        if (iM != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iU))), parcel);
        }
        int i11 = iA + iDataPosition;
        if (i11 >= iDataPosition && i11 <= parcel.dataSize()) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i11).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i11);
        throw new ParseException(sb2.toString(), parcel);
    }

    private static void D(Parcel parcel, int i11, int i12) {
        int iA = A(parcel, i11);
        if (iA == i12) {
            return;
        }
        String hexString = Integer.toHexString(iA);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iA).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(iA);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new ParseException(sb2.toString(), parcel);
    }

    private static void E(Parcel parcel, int i11, int i12, int i13) {
        if (i12 == i13) {
            return;
        }
        String hexString = Integer.toHexString(i12);
        int length = String.valueOf(i13).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i12).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i13);
        sb2.append(" got ");
        sb2.append(i12);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new ParseException(sb2.toString(), parcel);
    }

    @NonNull
    public static Bundle a(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iA);
        return bundle;
    }

    @NonNull
    public static byte[] b(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iA);
        return bArrCreateByteArray;
    }

    @NonNull
    public static byte[][] c(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        byte[][] bArr = new byte[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iA);
        return bArr;
    }

    @NonNull
    public static int[] d(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iA);
        return iArrCreateIntArray;
    }

    @NonNull
    public static ArrayList<Integer> e(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i12 = parcel.readInt();
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iA);
        return arrayList;
    }

    @NonNull
    public static <T extends Parcelable> T f(@NonNull Parcel parcel, int i11, @NonNull Parcelable.Creator<T> creator) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iA);
        return tCreateFromParcel;
    }

    @NonNull
    public static String g(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iA);
        return string;
    }

    @NonNull
    public static String[] h(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iA);
        return strArrCreateStringArray;
    }

    @NonNull
    public static ArrayList<String> i(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    public static <T> T[] j(@NonNull Parcel parcel, int i11, @NonNull Parcelable.Creator<T> creator) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> k(@NonNull Parcel parcel, int i11, @NonNull Parcelable.Creator<T> creator) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateTypedArrayList;
    }

    public static void l(@NonNull Parcel parcel, int i11) {
        if (parcel.dataPosition() == i11) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i11);
        throw new ParseException(sb2.toString(), parcel);
    }

    public static int m(int i11) {
        return (char) i11;
    }

    public static boolean n(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 4);
        return parcel.readInt() != 0;
    }

    @NonNull
    public static Boolean o(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        if (iA == 0) {
            return null;
        }
        E(parcel, i11, iA, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static byte p(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 4);
        return (byte) parcel.readInt();
    }

    public static double q(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 8);
        return parcel.readDouble();
    }

    @NonNull
    public static Double r(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        if (iA == 0) {
            return null;
        }
        E(parcel, i11, iA, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float s(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 4);
        return parcel.readFloat();
    }

    @NonNull
    public static Float t(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        if (iA == 0) {
            return null;
        }
        E(parcel, i11, iA, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int u(@NonNull Parcel parcel) {
        return parcel.readInt();
    }

    @NonNull
    public static IBinder v(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iA);
        return strongBinder;
    }

    public static int w(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 4);
        return parcel.readInt();
    }

    @NonNull
    public static Integer x(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        if (iA == 0) {
            return null;
        }
        E(parcel, i11, iA, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long y(@NonNull Parcel parcel, int i11) {
        D(parcel, i11, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long z(@NonNull Parcel parcel, int i11) {
        int iA = A(parcel, i11);
        if (iA == 0) {
            return null;
        }
        E(parcel, i11, iA, 8);
        return Long.valueOf(parcel.readLong());
    }
}
