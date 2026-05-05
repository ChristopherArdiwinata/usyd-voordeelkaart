package a8;

import a8.b;
import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static final SimpleDateFormat U;
    private static final SimpleDateFormat V;
    private static final d[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final d[] f980a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final d[] f981b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final d[] f982c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final d[] f983d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final d f984e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final d[] f985f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final d[] f986g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final d[] f987h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final d[] f988i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final d[][] f989j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final d[] f990k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final HashMap<Integer, d>[] f991l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashMap<String, d>[] f992m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final Set<String> f993n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f994o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final Charset f995p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final byte[] f996q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final byte[] f997r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Pattern f998s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f999t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f1000u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f1002v0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f1008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f1009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, c>[] f1012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f1013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f1014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f1020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f1026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f1001v = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List<Integer> f1003w = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f1004x = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f1005y = {8, 8, 8};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f1006z = {4};
    public static final int[] A = {8};
    static final byte[] B = {-1, -40, -1};
    private static final byte[] C = {102, 116, 121, 112};
    private static final byte[] D = {109, 105, 102, 49};
    private static final byte[] E = {104, 101, 105, 99};
    private static final byte[] F = {97, 118, 105, 102};
    private static final byte[] G = {97, 118, 105, 115};
    private static final byte[] H = {79, 76, 89, 77, 80, 0};
    private static final byte[] I = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] J = {-119, 80, 78, 71, 13, 10, 26, 10};
    static final byte[] K = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    private static final byte[] L = {82, 73, 70, 70};
    private static final byte[] M = {87, 69, 66, 80};
    private static final byte[] N = {69, 88, 73, 70};
    private static final byte[] O = {-99, 1, 42};
    private static final byte[] P = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] R = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] T = "ANMF".getBytes(Charset.defaultCharset());
    private static final String[] W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    private static final int[] X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final byte[] Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f1039d;

        c(int i11, int i12, byte[] bArr) {
            this(i11, i12, -1L, bArr);
        }

        public static c a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new c(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f995p0);
            return new c(1, bytes.length, bytes);
        }

        public static c b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d11 : dArr) {
                byteBufferWrap.putDouble(d11);
            }
            return new c(12, dArr.length, byteBufferWrap.array());
        }

        public static c c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i11 : iArr) {
                byteBufferWrap.putInt(i11);
            }
            return new c(9, iArr.length, byteBufferWrap.array());
        }

        public static c d(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[10] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f1044a);
                byteBufferWrap.putInt((int) eVar.f1045b);
            }
            return new c(10, eVarArr.length, byteBufferWrap.array());
        }

        public static c e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f995p0);
            return new c(2, bytes.length, bytes);
        }

        public static c f(long j11, ByteOrder byteOrder) {
            return g(new long[]{j11}, byteOrder);
        }

        public static c g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j11 : jArr) {
                byteBufferWrap.putInt((int) j11);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c h(e eVar, ByteOrder byteOrder) {
            return i(new e[]{eVar}, byteOrder);
        }

        public static c i(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f1044a);
                byteBufferWrap.putInt((int) eVar.f1045b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c j(int i11, ByteOrder byteOrder) {
            return k(new int[]{i11}, byteOrder);
        }

        public static c k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i11 : iArr) {
                byteBufferWrap.putShort((short) i11);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                if (((long[]) objO).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                if (((int[]) objO).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objO;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i11 < jArr.length) {
                    sb2.append(jArr[i11]);
                    i11++;
                    if (i11 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i11 < iArr.length) {
                    sb2.append(iArr[i11]);
                    i11++;
                    if (i11 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i11 < dArr.length) {
                    sb2.append(dArr[i11]);
                    i11++;
                    if (i11 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objO instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objO;
            while (i11 < eVarArr.length) {
                sb2.append(eVarArr[i11].f1044a);
                sb2.append('/');
                sb2.append(eVarArr[i11].f1045b);
                i11++;
                if (i11 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:18:0x0031 */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:124:? A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object o(java.nio.ByteOrder r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: a8.a.c.o(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + a.W[this.f1036a] + ", data length:" + this.f1039d.length + ")";
        }

        c(int i11, int i12, long j11, byte[] bArr) {
            this.f1036a = i11;
            this.f1037b = i12;
            this.f1038c = j11;
            this.f1039d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1045b;

        /* synthetic */ e(long j11, long j12, C0004a c0004a) {
            this(j11, j12);
        }

        public static e b(double d11) {
            long j11;
            long j12;
            long j13 = 1;
            if (d11 >= 9.223372036854776E18d || d11 <= -9.223372036854776E18d) {
                return new e(d11 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d11);
            long j14 = 0;
            long j15 = 1;
            double d12 = dAbs;
            long j16 = 0;
            while (true) {
                double d13 = d12 % 1.0d;
                long j17 = (long) (d12 - d13);
                j11 = j16 + (j17 * j13);
                j12 = (j17 * j14) + j15;
                d12 = 1.0d / d13;
                long j18 = j13;
                if (Math.abs(dAbs - (j11 / j12)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j15 = j14;
                j13 = j11;
                j16 = j18;
                j14 = j12;
            }
            if (d11 < 0.0d) {
                j11 = -j11;
            }
            return new e(j11, j12);
        }

        public double a() {
            return this.f1044a / this.f1045b;
        }

        public String toString() {
            return this.f1044a + "/" + this.f1045b;
        }

        private e(long j11, long j12) {
            if (j12 == 0) {
                this.f1044a = 0L;
                this.f1045b = 1L;
            } else {
                this.f1044a = j11;
                this.f1045b = j12;
            }
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        Z = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f980a0 = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f981b0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f982c0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f983d0 = dVarArr5;
        f984e0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f985f0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f986g0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f987h0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f988i0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f989j0 = dVarArr10;
        f990k0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f991l0 = new HashMap[dVarArr10.length];
        f992m0 = new HashMap[dVarArr10.length];
        f993n0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f994o0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f995p0 = charsetForName;
        f996q0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f997r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        U = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i11 = 0;
        while (true) {
            d[][] dVarArr11 = f989j0;
            if (i11 >= dVarArr11.length) {
                HashMap<Integer, Integer> map = f994o0;
                d[] dVarArr12 = f990k0;
                map.put(Integer.valueOf(dVarArr12[0].f1040a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f1040a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f1040a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f1040a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f1040a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f1040a), 8);
                f998s0 = Pattern.compile(".*[1-9].*");
                f999t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f1000u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f1002v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f991l0[i11] = new HashMap<>();
            f992m0[i11] = new HashMap<>();
            for (d dVar : dVarArr11[i11]) {
                f991l0[i11].put(Integer.valueOf(dVar.f1040a), dVar);
                f992m0[i11].put(dVar.f1041b, dVar);
            }
            i11++;
        }
    }

    public a(String str) throws Throwable {
        d[][] dVarArr = f989j0;
        this.f1012f = new HashMap[dVarArr.length];
        this.f1013g = new HashSet(dVarArr.length);
        this.f1014h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        B(str);
    }

    private void A(b bVar, HashMap<String, c> map) throws IOException {
        int i11;
        c cVar = map.get("StripOffsets");
        c cVar2 = map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrB = a8.b.b(cVar.o(this.f1014h));
        long[] jArrB2 = a8.b.b(cVar2.o(this.f1014h));
        if (jArrB == null || jArrB.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrB2 == null || jArrB2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrB.length != jArrB2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j11 = 0;
        for (long j12 : jArrB2) {
            j11 += j12;
        }
        int i12 = (int) j11;
        byte[] bArr = new byte[i12];
        int i13 = 1;
        this.f1017k = true;
        this.f1016j = true;
        this.f1015i = true;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < jArrB.length) {
            int i17 = (int) jArrB[i14];
            int i18 = (int) jArrB2[i14];
            if (i14 < jArrB.length - i13) {
                i11 = i14;
                if (i17 + i18 != jArrB[i11 + 1]) {
                    this.f1017k = false;
                }
            } else {
                i11 = i14;
            }
            int i19 = i17 - i15;
            if (i19 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.u(i19);
                int i21 = i15 + i19;
                byte[] bArr2 = new byte[i18];
                try {
                    bVar.readFully(bArr2);
                    i15 = i21 + i18;
                    System.arraycopy(bArr2, 0, bArr, i16, i18);
                    i16 += i18;
                    i14 = i11 + 1;
                    i13 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i18 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i19 + " bytes.");
                return;
            }
        }
        this.f1020n = bArr;
        if (this.f1017k) {
            this.f1018l = (int) jArrB[0];
            this.f1019m = i12;
        }
    }

    private void B(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f1009c = null;
        this.f1007a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (J(fileInputStream.getFD())) {
                this.f1008b = fileInputStream.getFD();
            } else {
                this.f1008b = null;
            }
            N(fileInputStream);
            a8.b.a(fileInputStream);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            a8.b.a(fileInputStream2);
            throw th;
        }
    }

    private int D(byte[] bArr) throws Throwable {
        b bVar;
        long j11;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            long length = bVar.readInt();
            byte[] bArr2 = new byte[4];
            bVar.readFully(bArr2);
            if (!Arrays.equals(bArr2, C)) {
                bVar.close();
                return 0;
            }
            if (length == 1) {
                length = bVar.readLong();
                j11 = 16;
                if (length < 16) {
                    bVar.close();
                    return 0;
                }
            } else {
                j11 = 8;
            }
            if (length > bArr.length) {
                length = bArr.length;
            }
            long j12 = length - j11;
            if (j12 < 8) {
                bVar.close();
                return 0;
            }
            byte[] bArr3 = new byte[4];
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            for (long j13 = 0; j13 < j12 / 4; j13++) {
                try {
                    bVar.readFully(bArr3);
                    if (j13 != 1) {
                        if (Arrays.equals(bArr3, D)) {
                            z11 = true;
                        } else if (Arrays.equals(bArr3, E)) {
                            z12 = true;
                        } else if (Arrays.equals(bArr3, F) || Arrays.equals(bArr3, G)) {
                            z13 = true;
                        }
                        if (!z11) {
                            continue;
                        } else {
                            if (z12) {
                                bVar.close();
                                return 12;
                            }
                            if (z13) {
                                bVar.close();
                                return 15;
                            }
                        }
                    }
                } catch (EOFException unused) {
                    bVar.close();
                    return 0;
                }
            }
            bVar.close();
        } catch (Exception e12) {
            e = e12;
            bVar2 = bVar;
            if (f1001v) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (bVar2 != null) {
                bVar2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
        return 0;
    }

    private static boolean E(byte[] bArr) throws IOException {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = B;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    private boolean F(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderQ = Q(bVar2);
                this.f1014h = byteOrderQ;
                bVar2.s(byteOrderQ);
                short s11 = bVar2.readShort();
                boolean z11 = s11 == 20306 || s11 == 21330;
                bVar2.close();
                return z11;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean G(byte[] bArr) throws IOException {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = J;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    private boolean H(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i11 = 0; i11 < bytes.length; i11++) {
            if (bArr[i11] != bytes[i11]) {
                return false;
            }
        }
        return true;
    }

    private boolean I(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderQ = Q(bVar2);
                this.f1014h = byteOrderQ;
                bVar2.s(byteOrderQ);
                boolean z11 = bVar2.readShort() == 85;
                bVar2.close();
                return z11;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean J(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f1001v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean K(HashMap<String, c> map) {
        c cVar;
        int iM;
        c cVar2 = map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.o(this.f1014h);
            int[] iArr2 = f1005y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f1010d == 3 && (cVar = map.get("PhotometricInterpretation")) != null && (((iM = cVar.m(this.f1014h)) == 1 && Arrays.equals(iArr, A)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f1001v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean L(HashMap<String, c> map) {
        c cVar = map.get("ImageLength");
        c cVar2 = map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m(this.f1014h) <= 512 && cVar2.m(this.f1014h) <= 512;
    }

    private boolean M(byte[] bArr) throws IOException {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = L;
            if (i11 >= bArr2.length) {
                int i12 = 0;
                while (true) {
                    byte[] bArr3 = M;
                    if (i12 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[L.length + i12 + 4] != bArr3[i12]) {
                        return false;
                    }
                    i12++;
                }
            } else {
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:12:0x001c, B:14:0x0020, B:15:0x002e, B:17:0x0036, B:19:0x003f, B:38:0x0071, B:25:0x0050, B:32:0x005e, B:35:0x0066, B:36:0x006a, B:37:0x006e, B:39:0x007b, B:41:0x0085, B:44:0x008d, B:47:0x0095, B:50:0x009d, B:55:0x00ab, B:57:0x00af), top: B:66:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void N(java.io.InputStream r5) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.a.N(java.io.InputStream):void");
    }

    private void O(b bVar) throws IOException {
        ByteOrder byteOrderQ = Q(bVar);
        this.f1014h = byteOrderQ;
        bVar.s(byteOrderQ);
        int unsignedShort = bVar.readUnsignedShort();
        int i11 = this.f1010d;
        if (i11 != 7 && i11 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i12 = bVar.readInt();
        if (i12 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i12);
        }
        int i13 = i12 - 8;
        if (i13 > 0) {
            bVar.u(i13);
        }
    }

    private void P() {
        for (int i11 = 0; i11 < this.f1012f.length; i11++) {
            Log.d("ExifInterface", "The size of tag group[" + i11 + "]: " + this.f1012f[i11].size());
            for (Map.Entry<String, c> entry : this.f1012f[i11].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.f1014h) + "'");
            }
        }
    }

    private ByteOrder Q(b bVar) throws IOException {
        short s11 = bVar.readShort();
        if (s11 == 18761) {
            if (f1001v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s11 == 19789) {
            if (f1001v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s11));
    }

    private void R(byte[] bArr, int i11) throws IOException {
        f fVar = new f(bArr);
        O(fVar);
        S(fVar, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0285  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void S(a8.a.f r26, int r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.a.S(a8.a$f, int):void");
    }

    private void T(int i11, String str, String str2) {
        if (this.f1012f[i11].isEmpty() || this.f1012f[i11].get(str) == null) {
            return;
        }
        HashMap<String, c> map = this.f1012f[i11];
        map.put(str2, map.get(str));
        this.f1012f[i11].remove(str);
    }

    private void U(f fVar, int i11) throws Throwable {
        c cVar = this.f1012f[i11].get("ImageLength");
        c cVar2 = this.f1012f[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = this.f1012f[i11].get("JPEGInterchangeFormat");
            c cVar4 = this.f1012f[i11].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int iM = cVar3.m(this.f1014h);
            int iM2 = cVar3.m(this.f1014h);
            fVar.seek(iM);
            byte[] bArr = new byte[iM2];
            fVar.readFully(bArr);
            m(new b(bArr), iM, i11);
        }
    }

    private void W(b bVar) throws Throwable {
        HashMap<String, c> map = this.f1012f[4];
        c cVar = map.get("Compression");
        if (cVar == null) {
            this.f1021o = 6;
            z(bVar, map);
            return;
        }
        int iM = cVar.m(this.f1014h);
        this.f1021o = iM;
        if (iM != 1) {
            if (iM == 6) {
                z(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (K(map)) {
            A(bVar, map);
        }
    }

    private static boolean X(int i11) {
        return (i11 == 4 || i11 == 9 || i11 == 13 || i11 == 14) ? false : true;
    }

    private void Y(int i11, int i12) throws Throwable {
        if (this.f1012f[i11].isEmpty() || this.f1012f[i12].isEmpty()) {
            if (f1001v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.f1012f[i11].get("ImageLength");
        c cVar2 = this.f1012f[i11].get("ImageWidth");
        c cVar3 = this.f1012f[i12].get("ImageLength");
        c cVar4 = this.f1012f[i12].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f1001v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f1001v) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = cVar.m(this.f1014h);
        int iM2 = cVar2.m(this.f1014h);
        int iM3 = cVar3.m(this.f1014h);
        int iM4 = cVar4.m(this.f1014h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, c>[] mapArr = this.f1012f;
        HashMap<String, c> map = mapArr[i11];
        mapArr[i11] = mapArr[i12];
        mapArr[i12] = map;
    }

    private static void Z(CRC32 crc32, int i11) {
        crc32.update(i11 >>> 24);
        crc32.update(i11 >>> 16);
        crc32.update(i11 >>> 8);
        crc32.update(i11);
    }

    private void a0(f fVar, int i11) throws Throwable {
        c cVarJ;
        c cVarJ2;
        c cVar = this.f1012f[i11].get("DefaultCropSize");
        c cVar2 = this.f1012f[i11].get("SensorTopBorder");
        c cVar3 = this.f1012f[i11].get("SensorLeftBorder");
        c cVar4 = this.f1012f[i11].get("SensorBottomBorder");
        c cVar5 = this.f1012f[i11].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                U(fVar, i11);
                return;
            }
            int iM = cVar2.m(this.f1014h);
            int iM2 = cVar4.m(this.f1014h);
            int iM3 = cVar5.m(this.f1014h);
            int iM4 = cVar3.m(this.f1014h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            c cVarJ3 = c.j(iM2 - iM, this.f1014h);
            c cVarJ4 = c.j(iM3 - iM4, this.f1014h);
            this.f1012f[i11].put("ImageLength", cVarJ3);
            this.f1012f[i11].put("ImageWidth", cVarJ4);
            return;
        }
        if (cVar.f1036a == 5) {
            e[] eVarArr = (e[]) cVar.o(this.f1014h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarJ = c.h(eVarArr[0], this.f1014h);
            cVarJ2 = c.h(eVarArr[1], this.f1014h);
        } else {
            int[] iArr = (int[]) cVar.o(this.f1014h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarJ = c.j(iArr[0], this.f1014h);
            cVarJ2 = c.j(iArr[1], this.f1014h);
        }
        this.f1012f[i11].put("ImageWidth", cVarJ);
        this.f1012f[i11].put("ImageLength", cVarJ2);
    }

    private void b0() throws Throwable {
        Y(0, 5);
        Y(0, 4);
        Y(5, 4);
        c cVar = this.f1012f[1].get("PixelXDimension");
        c cVar2 = this.f1012f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f1012f[0].put("ImageWidth", cVar);
            this.f1012f[0].put("ImageLength", cVar2);
        }
        if (this.f1012f[4].isEmpty() && L(this.f1012f[5])) {
            HashMap<String, c>[] mapArr = this.f1012f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!L(this.f1012f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        T(0, "ThumbnailOrientation", "Orientation");
        T(0, "ThumbnailImageLength", "ImageLength");
        T(0, "ThumbnailImageWidth", "ImageWidth");
        T(5, "ThumbnailOrientation", "Orientation");
        T(5, "ThumbnailImageLength", "ImageLength");
        T(5, "ThumbnailImageWidth", "ImageWidth");
        T(4, "Orientation", "ThumbnailOrientation");
        T(4, "ImageLength", "ThumbnailImageLength");
        T(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void e() {
        String strH = h("DateTimeOriginal");
        if (strH != null && h("DateTime") == null) {
            this.f1012f[0].put("DateTime", c.e(strH));
        }
        if (h("ImageWidth") == null) {
            this.f1012f[0].put("ImageWidth", c.f(0L, this.f1014h));
        }
        if (h("ImageLength") == null) {
            this.f1012f[0].put("ImageLength", c.f(0L, this.f1014h));
        }
        if (h("Orientation") == null) {
            this.f1012f[0].put("Orientation", c.f(0L, this.f1014h));
        }
        if (h("LightSource") == null) {
            this.f1012f[1].put("LightSource", c.f(0L, this.f1014h));
        }
    }

    private static double f(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d12 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d13 = d11 + (d12 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals(m20.a.f49005b) && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d13;
            }
            return -d13;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    private c k(String str) {
        c cVar;
        c cVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f1001v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && x(this.f1010d) == 2 && (cVar2 = this.f1026t) != null) {
            return cVar2;
        }
        for (int i11 = 0; i11 < f989j0.length; i11++) {
            c cVar3 = this.f1012f[i11].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.f1026t) == null) {
            return null;
        }
        return cVar;
    }

    private void l(f fVar, int i11) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i11 == 15 && i12 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                b.a.a(mediaMetadataRetriever, new C0004a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f1012f[0].put("ImageWidth", c.j(Integer.parseInt(strExtractMetadata), this.f1014h));
                }
                if (strExtractMetadata3 != null) {
                    this.f1012f[0].put("ImageLength", c.j(Integer.parseInt(strExtractMetadata3), this.f1014h));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    this.f1012f[0].put("Orientation", c.j(i13 != 90 ? i13 != 180 ? i13 != 270 ? 1 : 8 : 3 : 6, this.f1014h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.seek(i14);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, f996q0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    fVar.readFully(bArr2);
                    this.f1022p = i16;
                    R(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j11 = i18;
                    fVar.seek(j11);
                    byte[] bArr3 = new byte[i19];
                    fVar.readFully(bArr3);
                    this.f1026t = new c(1, i19, j11, bArr3);
                    this.f1027u = true;
                }
                if (f1001v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (RuntimeException e11) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e11);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00ab. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00ae. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x00b1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015c A[LOOP:0: B:10:0x0037->B:57:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0162 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m(a8.a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.a.m(a8.a$b, int, int):void");
    }

    private int o(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (E(bArr)) {
            return 4;
        }
        if (H(bArr)) {
            return 9;
        }
        int iD = D(bArr);
        if (iD != 0) {
            return iD;
        }
        if (F(bArr)) {
            return 7;
        }
        if (I(bArr)) {
            return 10;
        }
        if (G(bArr)) {
            return 13;
        }
        return M(bArr) ? 14 : 0;
    }

    private void p(f fVar) throws Throwable {
        int i11;
        int i12;
        s(fVar);
        c cVar = this.f1012f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f1039d);
            fVar2.s(this.f1014h);
            byte[] bArr = H;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.seek(0L);
            byte[] bArr3 = I;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.seek(12L);
            }
            S(fVar2, 6);
            c cVar2 = this.f1012f[7].get("PreviewImageStart");
            c cVar3 = this.f1012f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f1012f[5].put("JPEGInterchangeFormat", cVar2);
                this.f1012f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = this.f1012f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.o(this.f1014h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i13 = iArr[2];
                int i14 = iArr[0];
                if (i13 <= i14 || (i11 = iArr[3]) <= (i12 = iArr[1])) {
                    return;
                }
                int i15 = (i13 - i14) + 1;
                int i16 = (i11 - i12) + 1;
                if (i15 < i16) {
                    int i17 = i15 + i16;
                    i16 = i17 - i16;
                    i15 = i17 - i16;
                }
                c cVarJ = c.j(i15, this.f1014h);
                c cVarJ2 = c.j(i16, this.f1014h);
                this.f1012f[0].put("ImageWidth", cVarJ);
                this.f1012f[0].put("ImageLength", cVarJ2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r17.f1027u = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q(a8.a.b r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.a.q(a8.a$b):void");
    }

    private void r(b bVar) throws Throwable {
        boolean z11 = f1001v;
        if (z11) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.u(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i11 = ByteBuffer.wrap(bArr).getInt();
        int i12 = ByteBuffer.wrap(bArr2).getInt();
        int i13 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i12];
        bVar.u(i11 - bVar.f());
        bVar.readFully(bArr4);
        m(new b(bArr4), i11, 5);
        bVar.u(i13 - bVar.f());
        bVar.s(ByteOrder.BIG_ENDIAN);
        int i14 = bVar.readInt();
        if (z11) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i14);
        }
        for (int i15 = 0; i15 < i14; i15++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f984e0.f1040a) {
                short s11 = bVar.readShort();
                short s12 = bVar.readShort();
                c cVarJ = c.j(s11, this.f1014h);
                c cVarJ2 = c.j(s12, this.f1014h);
                this.f1012f[0].put("ImageLength", cVarJ);
                this.f1012f[0].put("ImageWidth", cVarJ2);
                if (f1001v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s11) + ", width: " + ((int) s12));
                    return;
                }
                return;
            }
            bVar.u(unsignedShort2);
        }
    }

    private void s(f fVar) throws Throwable {
        c cVar;
        O(fVar);
        S(fVar, 0);
        a0(fVar, 0);
        a0(fVar, 5);
        a0(fVar, 4);
        b0();
        if (this.f1010d != 8 || (cVar = this.f1012f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f1039d);
        fVar2.s(this.f1014h);
        fVar2.u(6);
        S(fVar2, 9);
        c cVar2 = this.f1012f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f1012f[1].put("ColorSpace", cVar2);
        }
    }

    private void u(f fVar) throws Throwable {
        if (f1001v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        s(fVar);
        c cVar = this.f1012f[0].get("JpgFromRaw");
        if (cVar != null) {
            m(new b(cVar.f1039d), (int) cVar.f1038c, 5);
        }
        c cVar2 = this.f1012f[0].get("ISO");
        c cVar3 = this.f1012f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f1012f[1].put("PhotographicSensitivity", cVar2);
    }

    private boolean v(f fVar) throws IOException {
        byte[] bArr = f996q0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrG = fVar.g();
        this.f1022p = bArr.length;
        R(bArrG, 0);
        return true;
    }

    private void w(b bVar) throws Throwable {
        if (f1001v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.s(ByteOrder.LITTLE_ENDIAN);
        bVar.u(L.length);
        int i11 = bVar.readInt() + 8;
        byte[] bArr = M;
        bVar.u(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i12 = bVar.readInt();
                int i13 = length + 8;
                if (Arrays.equals(N, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i12];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f996q0;
                    if (a8.b.c(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i12);
                    }
                    this.f1022p = i13;
                    R(bArrCopyOfRange, 0);
                    W(new b(bArrCopyOfRange));
                    return;
                }
                if (i12 % 2 == 1) {
                    i12++;
                }
                length = i13 + i12;
                if (length == i11) {
                    return;
                }
                if (length > i11) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.u(i12);
            } catch (EOFException e11) {
                throw new IOException("Encountered corrupt WebP file.", e11);
            }
        }
    }

    private static int x(int i11) {
        if (i11 != 4) {
            return (i11 == 9 || i11 == 15 || i11 == 12 || i11 == 13) ? 2 : 1;
        }
        return 3;
    }

    private static Pair<Integer, Integer> y(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairY = y(strArrSplit[0]);
            if (((Integer) pairY.first).intValue() == 2) {
                return pairY;
            }
            for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                Pair<Integer, Integer> pairY2 = y(strArrSplit[i11]);
                int iIntValue = (((Integer) pairY2.first).equals(pairY.first) || ((Integer) pairY2.second).equals(pairY.first)) ? ((Integer) pairY.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairY.second).intValue() == -1 || !(((Integer) pairY2.first).equals(pairY.second) || ((Integer) pairY2.second).equals(pairY.second))) ? -1 : ((Integer) pairY.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairY;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j11 = Long.parseLong(str);
                    return (j11 < 0 || j11 > 65535) ? j11 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j12 = (long) Double.parseDouble(strArrSplit2[0]);
                long j13 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j12 >= 0 && j13 >= 0) {
                    if (j12 <= 2147483647L && j13 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void z(b bVar, HashMap<String, c> map) throws Throwable {
        c cVar = map.get("JPEGInterchangeFormat");
        c cVar2 = map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM = cVar.m(this.f1014h);
        int iM2 = cVar2.m(this.f1014h);
        if (this.f1010d == 7) {
            iM += this.f1023q;
        }
        if (iM > 0 && iM2 > 0) {
            this.f1015i = true;
            if (this.f1007a == null && this.f1009c == null && this.f1008b == null) {
                byte[] bArr = new byte[iM2];
                bVar.u(iM);
                bVar.readFully(bArr);
                this.f1020n = bArr;
            }
            this.f1018l = iM;
            this.f1019m = iM2;
        }
        if (f1001v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iM2);
        }
    }

    public boolean C() {
        int iJ = j("Orientation", 1);
        return iJ == 2 || iJ == 7 || iJ == 4 || iJ == 5;
    }

    public void V(String str, String str2) {
        d dVar;
        int i11;
        String str3;
        int i12;
        int i13;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f1001v) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i14 = 2;
        String str5 = "/";
        int i15 = 1;
        if (strReplaceAll != null) {
            if (f993n0.contains(str4) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = e.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            } else if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f999t0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = f1000u0.matcher(strReplaceAll).find();
                boolean zFind2 = f1002v0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        int i16 = 0;
        if ("Xmp".equals(str4)) {
            boolean z11 = this.f1012f[0].containsKey("Xmp") || this.f1012f[5].containsKey("Xmp");
            int iX = x(this.f1010d);
            if ((iX == 2 && (this.f1026t != null || !z11)) || (iX == 3 && !z11)) {
                this.f1026t = strReplaceAll != null ? c.a(strReplaceAll) : null;
                return;
            }
        }
        int i17 = 0;
        while (i17 < f989j0.length) {
            if ((i17 != 4 || this.f1015i) && (dVar = f992m0[i17].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairY = y(strReplaceAll);
                    if (dVar.f1042c == ((Integer) pairY.first).intValue() || dVar.f1042c == ((Integer) pairY.second).intValue()) {
                        i11 = dVar.f1042c;
                    } else {
                        int i18 = dVar.f1043d;
                        if (i18 == -1 || !(i18 == ((Integer) pairY.first).intValue() || dVar.f1043d == ((Integer) pairY.second).intValue())) {
                            int i19 = dVar.f1042c;
                            if (i19 == i15 || i19 == 7 || i19 == i14) {
                                i11 = i19;
                            } else if (f1001v) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Given tag (");
                                sb2.append(str4);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = W;
                                sb2.append(strArr[dVar.f1042c]);
                                sb2.append(dVar.f1043d == -1 ? "" : ", " + strArr[dVar.f1043d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairY.first).intValue()]);
                                sb2.append(((Integer) pairY.second).intValue() != -1 ? ", " + strArr[((Integer) pairY.second).intValue()] : "");
                                sb2.append(")");
                                Log.d("ExifInterface", sb2.toString());
                            }
                        } else {
                            i11 = dVar.f1043d;
                        }
                    }
                    switch (i11) {
                        case 1:
                            str3 = str5;
                            i12 = i15;
                            i13 = i16;
                            this.f1012f[i17].put(str4, c.a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            str3 = str5;
                            i12 = i15;
                            i13 = i16;
                            this.f1012f[i17].put(str4, c.e(strReplaceAll));
                            break;
                        case 3:
                            str3 = str5;
                            i12 = i15;
                            i13 = i16;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i21 = i13; i21 < strArrSplit.length; i21++) {
                                iArr[i21] = Integer.parseInt(strArrSplit[i21]);
                            }
                            this.f1012f[i17].put(str4, c.k(iArr, this.f1014h));
                            break;
                        case 4:
                            str3 = str5;
                            i12 = i15;
                            i13 = i16;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i22 = i13; i22 < strArrSplit2.length; i22++) {
                                jArr[i22] = Long.parseLong(strArrSplit2[i22]);
                            }
                            this.f1012f[i17].put(str4, c.g(jArr, this.f1014h));
                            break;
                        case 5:
                            i12 = i15;
                            i13 = i16;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            e[] eVarArr = new e[strArrSplit3.length];
                            int i23 = i13;
                            while (i23 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i23].split(str5, -1);
                                eVarArr[i23] = new e((long) Double.parseDouble(strArrSplit4[i13]), (long) Double.parseDouble(strArrSplit4[i12]), null);
                                i23++;
                                str5 = str5;
                            }
                            str3 = str5;
                            this.f1012f[i17].put(str4, c.i(eVarArr, this.f1014h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (f1001v) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i11);
                            }
                            break;
                        case 9:
                            i12 = i15;
                            i13 = i16;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i24 = i13; i24 < strArrSplit5.length; i24++) {
                                iArr2[i24] = Integer.parseInt(strArrSplit5[i24]);
                            }
                            this.f1012f[i17].put(str4, c.c(iArr2, this.f1014h));
                            str3 = str5;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            e[] eVarArr2 = new e[strArrSplit6.length];
                            int i25 = i16;
                            while (i25 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i25].split(str5, -1);
                                int i26 = i15;
                                int i27 = i25;
                                eVarArr2[i27] = new e((long) Double.parseDouble(strArrSplit7[i16]), (long) Double.parseDouble(strArrSplit7[i26]), null);
                                i25 = i27 + 1;
                                i15 = i26;
                                strArrSplit6 = strArrSplit6;
                                i16 = i16;
                            }
                            i12 = i15;
                            i13 = i16;
                            this.f1012f[i17].put(str4, c.d(eVarArr2, this.f1014h));
                            str3 = str5;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i28 = i16; i28 < strArrSplit8.length; i28++) {
                                dArr[i28] = Double.parseDouble(strArrSplit8[i28]);
                            }
                            this.f1012f[i17].put(str4, c.b(dArr, this.f1014h));
                            break;
                    }
                } else {
                    this.f1012f[i17].remove(str4);
                }
                str3 = str5;
                i12 = i15;
                i13 = i16;
            } else {
                str3 = str5;
                i12 = i15;
                i13 = i16;
            }
            i17++;
            i15 = i12;
            i16 = i13;
            str5 = str3;
            i14 = 2;
        }
    }

    public double g(double d11) {
        double dI = i("GPSAltitude", -1.0d);
        int iJ = j("GPSAltitudeRef", -1);
        if (dI < 0.0d || iJ < 0) {
            return d11;
        }
        return dI * ((double) (iJ != 1 ? 1 : -1));
    }

    public String h(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarK = k(str);
        if (cVarK == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f993n0.contains(str)) {
                return cVarK.n(this.f1014h);
            }
            try {
                return Double.toString(cVarK.l(this.f1014h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i11 = cVarK.f1036a;
        if (i11 != 5 && i11 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarK.f1036a);
            return null;
        }
        e[] eVarArr = (e[]) cVarK.o(this.f1014h);
        if (eVarArr == null || eVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
            return null;
        }
        e eVar = eVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (eVar.f1044a / eVar.f1045b));
        e eVar2 = eVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (eVar2.f1044a / eVar2.f1045b));
        e eVar3 = eVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f1044a / eVar3.f1045b)));
    }

    public double i(String str, double d11) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarK = k(str);
        if (cVarK != null) {
            try {
                return cVarK.l(this.f1014h);
            } catch (NumberFormatException unused) {
            }
        }
        return d11;
    }

    public int j(String str, int i11) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarK = k(str);
        if (cVarK != null) {
            try {
                return cVarK.m(this.f1014h);
            } catch (NumberFormatException unused) {
            }
        }
        return i11;
    }

    public double[] n() {
        String strH = h("GPSLatitude");
        String strH2 = h("GPSLatitudeRef");
        String strH3 = h("GPSLongitude");
        String strH4 = h("GPSLongitudeRef");
        if (strH == null || strH2 == null || strH3 == null || strH4 == null) {
            return null;
        }
        try {
            return new double[]{f(strH, strH2), f(strH3, strH4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strH, strH2, strH3, strH4));
            return null;
        }
    }

    public int t() {
        switch (j("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DataInputStream f1031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f1032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f1033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f1034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1035e;

        b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f1035e = bArr.length;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f1031a.available();
        }

        public int e() {
            return this.f1035e;
        }

        public int f() {
            return this.f1032b;
        }

        public byte[] g() throws IOException {
            byte[] bArrCopyOf = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            int i11 = 0;
            while (true) {
                if (i11 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i12 = this.f1031a.read(bArrCopyOf, i11, bArrCopyOf.length - i11);
                if (i12 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i11);
                }
                i11 += i12;
                this.f1032b += i12;
            }
        }

        public long k() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f1032b++;
            return this.f1031a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f1032b++;
            return this.f1031a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f1032b++;
            int i11 = this.f1031a.read();
            if (i11 >= 0) {
                return (byte) i11;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f1032b += 2;
            return this.f1031a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i11, int i12) throws IOException {
            this.f1032b += i12;
            this.f1031a.readFully(bArr, i11, i12);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f1032b += 4;
            int i11 = this.f1031a.read();
            int i12 = this.f1031a.read();
            int i13 = this.f1031a.read();
            int i14 = this.f1031a.read();
            if ((i11 | i12 | i13 | i14) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1033c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
            }
            throw new IOException("Invalid byte order: " + this.f1033c);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f1032b += 8;
            int i11 = this.f1031a.read();
            int i12 = this.f1031a.read();
            int i13 = this.f1031a.read();
            int i14 = this.f1031a.read();
            int i15 = this.f1031a.read();
            int i16 = this.f1031a.read();
            int i17 = this.f1031a.read();
            int i18 = this.f1031a.read();
            if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1033c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8) + ((long) i11);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8) + ((long) i18);
            }
            throw new IOException("Invalid byte order: " + this.f1033c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f1032b += 2;
            int i11 = this.f1031a.read();
            int i12 = this.f1031a.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1033c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i12 << 8) + i11);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i11 << 8) + i12);
            }
            throw new IOException("Invalid byte order: " + this.f1033c);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f1032b += 2;
            return this.f1031a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f1032b++;
            return this.f1031a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f1032b += 2;
            int i11 = this.f1031a.read();
            int i12 = this.f1031a.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1033c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i12 << 8) + i11;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i11 << 8) + i12;
            }
            throw new IOException("Invalid byte order: " + this.f1033c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public void s(ByteOrder byteOrder) {
            this.f1033c = byteOrder;
        }

        @Override // java.io.DataInput
        public int skipBytes(int i11) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public void u(int i11) throws IOException {
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i11 - i12;
                int iSkip = (int) this.f1031a.skip(i13);
                if (iSkip <= 0) {
                    if (this.f1034d == null) {
                        this.f1034d = new byte[8192];
                    }
                    iSkip = this.f1031a.read(this.f1034d, 0, Math.min(8192, i13));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i11 + " bytes.");
                    }
                }
                i12 += iSkip;
            }
            this.f1032b += i12;
        }

        b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f1031a.read(bArr, i11, i12);
            this.f1032b += i13;
            return i13;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f1032b += bArr.length;
            this.f1031a.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f1031a = dataInputStream;
            dataInputStream.mark(0);
            this.f1032b = 0;
            this.f1033c = byteOrder;
            this.f1035e = inputStream instanceof b ? ((b) inputStream).e() : -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class f extends b {
        f(byte[] bArr) throws IOException {
            super(bArr);
            this.f1031a.mark(Integer.MAX_VALUE);
        }

        public void seek(long j11) throws IOException {
            int i11 = this.f1032b;
            if (i11 > j11) {
                this.f1032b = 0;
                this.f1031a.reset();
            } else {
                j11 -= (long) i11;
            }
            u((int) j11);
        }

        f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f1031a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1043d;

        d(String str, int i11, int i12) {
            this.f1041b = str;
            this.f1040a = i11;
            this.f1042c = i12;
            this.f1043d = -1;
        }

        boolean a(int i11) {
            int i12;
            int i13 = this.f1042c;
            if (i13 == 7 || i11 == 7 || i13 == i11 || (i12 = this.f1043d) == i11) {
                return true;
            }
            if ((i13 == 4 || i12 == 4) && i11 == 3) {
                return true;
            }
            if ((i13 == 9 || i12 == 9) && i11 == 8) {
                return true;
            }
            return (i13 == 12 || i12 == 12) && i11 == 11;
        }

        d(String str, int i11, int i12, int i13) {
            this.f1041b = str;
            this.f1040a = i11;
            this.f1042c = i12;
            this.f1043d = i13;
        }
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(java.io.InputStream r3, int r4) throws java.io.IOException {
        /*
            r2 = this;
            r2.<init>()
            a8.a$d[][] r0 = a8.a.f989j0
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r2.f1012f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r2.f1013g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r2.f1014h = r0
            if (r3 == 0) goto L57
            r0 = 0
            r2.f1007a = r0
            r1 = 1
            if (r4 != r1) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            r2.f1011e = r1
            if (r1 == 0) goto L29
            r2.f1009c = r0
            r2.f1008b = r0
            goto L53
        L29:
            boolean r4 = r3 instanceof android.content.res.AssetManager.AssetInputStream
            if (r4 == 0) goto L35
            r4 = r3
            android.content.res.AssetManager$AssetInputStream r4 = (android.content.res.AssetManager.AssetInputStream) r4
            r2.f1009c = r4
            r2.f1008b = r0
            goto L53
        L35:
            boolean r4 = r3 instanceof java.io.FileInputStream
            if (r4 == 0) goto L4f
            r4 = r3
            java.io.FileInputStream r4 = (java.io.FileInputStream) r4
            java.io.FileDescriptor r1 = r4.getFD()
            boolean r1 = J(r1)
            if (r1 == 0) goto L4f
            r2.f1009c = r0
            java.io.FileDescriptor r4 = r4.getFD()
            r2.f1008b = r4
            goto L53
        L4f:
            r2.f1009c = r0
            r2.f1008b = r0
        L53:
            r2.N(r3)
            return
        L57:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "inputStream cannot be null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.a.<init>(java.io.InputStream, int):void");
    }

    /* JADX INFO: renamed from: a8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    class C0004a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f1029b;

        C0004a(f fVar) {
            this.f1029b = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j11, byte[] bArr, int i11, int i12) throws IOException {
            if (i12 == 0) {
                return 0;
            }
            if (j11 < 0) {
                return -1;
            }
            try {
                long j12 = this.f1028a;
                if (j12 != j11) {
                    if (j12 >= 0 && j11 >= j12 + ((long) this.f1029b.available())) {
                        return -1;
                    }
                    this.f1029b.seek(j11);
                    this.f1028a = j11;
                }
                if (i12 > this.f1029b.available()) {
                    i12 = this.f1029b.available();
                }
                int i13 = this.f1029b.read(bArr, i11, i12);
                if (i13 >= 0) {
                    this.f1028a += (long) i13;
                    return i13;
                }
            } catch (IOException unused) {
            }
            this.f1028a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
