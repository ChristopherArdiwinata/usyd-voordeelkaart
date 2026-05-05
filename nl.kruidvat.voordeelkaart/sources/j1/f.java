package j1;

import android.location.Location;
import b1.y0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f40876c = "f";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f40877d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f40878e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f40879f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f40880g = i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f40881h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a8.a f40882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40883b = false;

    /* JADX INFO: compiled from: Exif.java */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    private static final class d {

        /* JADX INFO: compiled from: Exif.java */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final double f40884a;

            a(double d11) {
                this.f40884a = d11;
            }

            double a() {
                return this.f40884a / 2.23694d;
            }
        }

        static a a(double d11) {
            return new a(d11 * 0.621371d);
        }

        static a b(double d11) {
            return new a(d11 * 1.15078d);
        }

        static a c(double d11) {
            return new a(d11);
        }
    }

    private f(a8.a aVar) {
        this.f40882a = aVar;
    }

    private static Date a(String str) throws ParseException {
        return f40877d.get().parse(str);
    }

    private static Date b(String str) throws ParseException {
        return f40879f.get().parse(str);
    }

    private static Date c(String str) throws ParseException {
        return f40878e.get().parse(str);
    }

    public static f e(File file) throws IOException {
        return f(file.toString());
    }

    public static f f(String str) throws IOException {
        return new f(new a8.a(str));
    }

    public static f g(androidx.camera.core.o oVar) throws IOException {
        ByteBuffer byteBufferJ = oVar.O0()[0].j();
        byteBufferJ.rewind();
        byte[] bArr = new byte[byteBufferJ.capacity()];
        byteBufferJ.get(bArr);
        return h(new ByteArrayInputStream(bArr));
    }

    public static f h(InputStream inputStream) throws IOException {
        return new f(new a8.a(inputStream));
    }

    public static List<String> i() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    private long s(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return b(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private long t(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return a(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return c(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return s(str + " " + str2);
    }

    public void d(f fVar) {
        ArrayList<String> arrayList = new ArrayList(f40880g);
        arrayList.removeAll(f40881h);
        for (String str : arrayList) {
            String strH = this.f40882a.h(str);
            String strH2 = fVar.f40882a.h(str);
            if (strH != null && !strH.equals(strH2)) {
                fVar.f40882a.V(str, strH);
            }
        }
    }

    public String j() {
        return this.f40882a.h("ImageDescription");
    }

    public int k() {
        return this.f40882a.j("ImageLength", 0);
    }

    public Location l() {
        double dA;
        String strH = this.f40882a.h("GPSProcessingMethod");
        double[] dArrN = this.f40882a.n();
        double dG = this.f40882a.g(0.0d);
        double dI = this.f40882a.i("GPSSpeed", 0.0d);
        String strH2 = this.f40882a.h("GPSSpeedRef");
        if (strH2 == null) {
            strH2 = "K";
        }
        long jT = t(this.f40882a.h("GPSDateStamp"), this.f40882a.h("GPSTimeStamp"));
        if (dArrN == null) {
            return null;
        }
        if (strH == null) {
            strH = f40876c;
        }
        Location location = new Location(strH);
        location.setLatitude(dArrN[0]);
        location.setLongitude(dArrN[1]);
        if (dG != 0.0d) {
            location.setAltitude(dG);
        }
        if (dI != 0.0d) {
            int iHashCode = strH2.hashCode();
            if (iHashCode == 75) {
                strH2.equals("K");
            } else if (iHashCode != 77) {
                if (iHashCode == 78 && strH2.equals("N")) {
                    dA = d.b(dI).a();
                }
                location.setSpeed((float) dA);
            } else {
                if (strH2.equals("M")) {
                    dA = d.c(dI).a();
                }
                location.setSpeed((float) dA);
            }
            dA = d.a(dI).a();
            location.setSpeed((float) dA);
        }
        if (jT != -1) {
            location.setTime(jT);
        }
        return location;
    }

    public int m() {
        return this.f40882a.j("Orientation", 0);
    }

    public int n() {
        switch (m()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long o() {
        long jS = s(this.f40882a.h("DateTimeOriginal"));
        if (jS == -1) {
            return -1L;
        }
        String strH = this.f40882a.h("SubSecTimeOriginal");
        if (strH == null) {
            return jS;
        }
        try {
            long j11 = Long.parseLong(strH);
            while (j11 > 1000) {
                j11 /= 10;
            }
            return jS + j11;
        } catch (NumberFormatException unused) {
            return jS;
        }
    }

    public int p() {
        return this.f40882a.j("ImageWidth", 0);
    }

    public boolean q() {
        return m() == 2;
    }

    public boolean r() {
        int iM = m();
        return iM == 4 || iM == 5 || iM == 7;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(p()), Integer.valueOf(k()), Integer.valueOf(n()), Boolean.valueOf(r()), Boolean.valueOf(q()), l(), Long.valueOf(o()), j());
    }

    public void u(int i11) {
        if (i11 % 90 != 0) {
            y0.l(f40876c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i11)));
            this.f40882a.V("Orientation", String.valueOf(0));
            return;
        }
        int i12 = i11 % 360;
        int iM = m();
        while (i12 < 0) {
            i12 += 90;
            switch (iM) {
                case 2:
                    iM = 5;
                    break;
                case 3:
                case 8:
                    iM = 6;
                    break;
                case 4:
                    iM = 7;
                    break;
                case 5:
                    iM = 4;
                    break;
                case 6:
                    iM = 1;
                    break;
                case 7:
                    iM = 2;
                    break;
                default:
                    iM = 8;
                    break;
            }
        }
        while (i12 > 0) {
            i12 -= 90;
            switch (iM) {
                case 2:
                    iM = 7;
                    break;
                case 3:
                    iM = 8;
                    break;
                case 4:
                    iM = 5;
                    break;
                case 5:
                    iM = 2;
                    break;
                case 6:
                    iM = 3;
                    break;
                case 7:
                    iM = 4;
                    break;
                case 8:
                    iM = 1;
                    break;
                default:
                    iM = 6;
                    break;
            }
        }
        this.f40882a.V("Orientation", String.valueOf(iM));
    }
}
