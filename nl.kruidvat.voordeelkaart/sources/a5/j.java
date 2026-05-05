package a5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: PathParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"La5/j;", "", "<init>", "()V", "", "pathData", "Ljava/util/ArrayList;", "La5/h;", "Lkotlin/collections/ArrayList;", "nodes", "a", "(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "[F", "nodeData", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float[] nodeData = new float[64];

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrayList b(j jVar, String str, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            arrayList = new ArrayList();
        }
        return jVar.a(str, arrayList);
    }

    public final ArrayList<h> a(String pathData, ArrayList<h> nodes) {
        int i11;
        char cCharAt;
        float fIntBitsToFloat;
        int length = pathData.length();
        int i12 = 0;
        while (i12 < length && kotlin.jvm.internal.s.k(pathData.charAt(i12), 32) <= 0) {
            i12++;
        }
        while (length > i12 && kotlin.jvm.internal.s.k(pathData.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i13 = 0;
        while (i12 < length) {
            while (true) {
                i11 = i12 + 1;
                cCharAt = pathData.charAt(i12);
                int i14 = cCharAt | ' ';
                if ((i14 - 97) * (i14 - 122) <= 0 && i14 != 101) {
                    break;
                }
                if (i11 >= length) {
                    cCharAt = 0;
                    break;
                }
                i12 = i11;
            }
            if (cCharAt != 0) {
                int i15 = cCharAt | ' ';
                if (i15 != 122) {
                    while (i11 < length && kotlin.jvm.internal.s.k(pathData.charAt(i11), 32) <= 0) {
                        i11++;
                    }
                    boolean z11 = i15 == 97;
                    int i16 = 0;
                    do {
                        long jA = (!z11 || 3 > i16 || i16 >= 5) ? b.a(pathData, i11, length) : b.a(pathData, i11, Math.min(i11 + 1, length));
                        i11 = (int) (jA >>> 32);
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jA & 4294967295L));
                        if (!Float.isNaN(fIntBitsToFloat)) {
                            float[] fArr = this.nodeData;
                            int i17 = i16 + 1;
                            fArr[i16] = fIntBitsToFloat;
                            if (i17 >= fArr.length) {
                                float[] fArr2 = new float[i17 * 2];
                                this.nodeData = fArr2;
                                kotlin.collections.n.k(fArr, fArr2, 0, 0, fArr.length);
                            }
                            i16 = i17;
                        }
                        while (i11 < length && (kotlin.jvm.internal.s.k(pathData.charAt(i11), 32) <= 0 || pathData.charAt(i11) == ',')) {
                            i11++;
                        }
                        if (i11 >= length) {
                            break;
                        }
                    } while (!Float.isNaN(fIntBitsToFloat));
                    i13 = i16;
                }
                i.a(cCharAt, nodes, this.nodeData, i13);
            }
            i12 = i11;
        }
        return nodes;
    }
}
