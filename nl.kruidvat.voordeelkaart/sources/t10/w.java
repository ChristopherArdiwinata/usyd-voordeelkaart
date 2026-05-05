package t10;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Type2CharStringParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f70459a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f70460b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Object> f70461c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f70462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f70463e;

    public w(String str, String str2) {
        this.f70462d = str;
        this.f70463e = str2;
    }

    private int a() {
        int i11 = this.f70459a + this.f70460b;
        int i12 = i11 / 8;
        return i11 % 8 > 0 ? i12 + 1 : i12;
    }

    private List<Object> c(byte[] bArr, byte[][] bArr2, byte[][] bArr3, boolean z11) throws IOException {
        if (z11) {
            this.f70459a = 0;
            this.f70460b = 0;
            this.f70461c = new ArrayList();
        }
        r rVar = new r(bArr);
        boolean z12 = bArr3 != null && bArr3.length > 0;
        boolean z13 = bArr2 != null && bArr2.length > 0;
        while (rVar.b()) {
            int iK = rVar.k();
            int i11 = 32768;
            if (iK == 10 && z12) {
                List<Object> list = this.f70461c;
                Integer num = (Integer) list.remove(list.size() - 1);
                int length = bArr3.length;
                if (length < 1240) {
                    i11 = 107;
                } else if (length < 33900) {
                    i11 = 1131;
                }
                int iIntValue = i11 + num.intValue();
                if (iIntValue < bArr3.length) {
                    c(bArr3[iIntValue], bArr2, bArr3, false);
                    List<Object> list2 = this.f70461c;
                    Object obj = list2.get(list2.size() - 1);
                    if ((obj instanceof p) && ((p) obj).a().a()[0] == 11) {
                        List<Object> list3 = this.f70461c;
                        list3.remove(list3.size() - 1);
                    }
                }
            } else if (iK == 29 && z13) {
                List<Object> list4 = this.f70461c;
                Integer num2 = (Integer) list4.remove(list4.size() - 1);
                int length2 = bArr2.length;
                if (length2 < 1240) {
                    i11 = 107;
                } else if (length2 < 33900) {
                    i11 = 1131;
                }
                int iIntValue2 = i11 + num2.intValue();
                if (iIntValue2 < bArr2.length) {
                    c(bArr2[iIntValue2], bArr2, bArr3, false);
                    List<Object> list5 = this.f70461c;
                    Object obj2 = list5.get(list5.size() - 1);
                    if ((obj2 instanceof p) && ((p) obj2).a().a()[0] == 11) {
                        List<Object> list6 = this.f70461c;
                        list6.remove(list6.size() - 1);
                    }
                }
            } else if (iK >= 0 && iK <= 27) {
                this.f70461c.add(e(iK, rVar));
            } else if (iK == 28) {
                this.f70461c.add(f(iK, rVar));
            } else if (iK >= 29 && iK <= 31) {
                this.f70461c.add(e(iK, rVar));
            } else {
                if (iK < 32 || iK > 255) {
                    throw new IllegalArgumentException();
                }
                this.f70461c.add(f(iK, rVar));
            }
        }
        return this.f70461c;
    }

    private List<Number> d() {
        ArrayList arrayList = new ArrayList();
        int size = this.f70461c.size();
        while (true) {
            size--;
            if (size <= -1) {
                break;
            }
            Object obj = this.f70461c.get(size);
            if (!(obj instanceof Number)) {
                break;
            }
            arrayList.add(0, (Number) obj);
        }
        return arrayList;
    }

    private p e(int i11, r rVar) throws IOException {
        if (i11 == 1 || i11 == 18) {
            this.f70459a += d().size() / 2;
        } else if (i11 == 3 || i11 == 19 || i11 == 20 || i11 == 23) {
            this.f70460b += d().size() / 2;
        }
        if (i11 == 12) {
            return new p(i11, rVar.k());
        }
        if (i11 != 19 && i11 != 20) {
            return new p(i11);
        }
        int iA = a() + 1;
        int[] iArr = new int[iA];
        iArr[0] = i11;
        for (int i12 = 1; i12 < iA; i12++) {
            iArr[i12] = rVar.k();
        }
        return new p(iArr);
    }

    private Number f(int i11, r rVar) throws IOException {
        if (i11 == 28) {
            return Integer.valueOf(rVar.j());
        }
        if (i11 >= 32 && i11 <= 246) {
            return Integer.valueOf(i11 - 139);
        }
        if (i11 >= 247 && i11 <= 250) {
            return Integer.valueOf(((i11 - 247) * 256) + rVar.k() + 108);
        }
        if (i11 >= 251 && i11 <= 254) {
            return Integer.valueOf((((-(i11 - 251)) * 256) - rVar.k()) - 108);
        }
        if (i11 != 255) {
            throw new IllegalArgumentException();
        }
        return Double.valueOf(((double) rVar.j()) + (((double) rVar.l()) / 65535.0d));
    }

    public List<Object> b(byte[] bArr, byte[][] bArr2, byte[][] bArr3) throws IOException {
        return c(bArr, bArr2, bArr3, true);
    }

    public w(String str, int i11) {
        this.f70462d = str;
        this.f70463e = String.format(Locale.US, "%04x", Integer.valueOf(i11));
    }
}
