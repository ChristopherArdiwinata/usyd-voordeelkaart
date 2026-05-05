package n4;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3796b;
import kotlin.C3875m1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(¨\u0006*"}, d2 = {"Ln4/b;", "", "<init>", "()V", "", "groupKey", "Lz3/m1;", "groupSourceInformation", "child", "Ll30/j0;", "b", "(ILz3/m1;Ljava/lang/Object;)V", "targetChild", "Ln4/d;", "c", "(ILz3/m1;Ljava/lang/Object;)Ln4/d;", "group", "g", "(Ljava/lang/Object;)Lz3/m1;", "", "e", "(Lz3/m1;)Z", "sourceInformation", "target", "a", "(ILz3/m1;Ljava/lang/Object;)Z", "", "i", "()Ljava/util/List;", "objectKey", "childData", "f", "(ILjava/lang/Object;Lz3/m1;Ljava/lang/Object;)V", "Lz3/b;", "anchor", "h", "(Lz3/b;)Lz3/m1;", "d", "(Lz3/b;)I", "", "Ljava/util/List;", "_trace", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<ComposeStackTraceFrame> _trace = new ArrayList();

    private final boolean a(int groupKey, C3875m1 sourceInformation, Object target) {
        ArrayList<Object> arrayListF = sourceInformation.f();
        boolean z11 = false;
        if (arrayListF == null) {
            if (!sourceInformation.getClosed()) {
                b(groupKey, sourceInformation, null);
                return true;
            }
            int dataStartOffset = sourceInformation.getDataStartOffset();
            int dataEndOffset = sourceInformation.getDataEndOffset();
            if (target instanceof Integer) {
                Number number = (Number) target;
                int iIntValue = number.intValue();
                if ((dataStartOffset <= iIntValue && iIntValue < dataEndOffset) || (dataStartOffset == dataEndOffset && dataStartOffset == number.intValue())) {
                    z11 = true;
                }
                if (z11) {
                    b(sourceInformation.getKey(), sourceInformation, null);
                }
            }
            return z11;
        }
        int size = arrayListF.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayListF.get(i11);
            if (obj instanceof C3796b) {
                if (kotlin.jvm.internal.s.e(obj, target)) {
                    b(sourceInformation.getKey(), sourceInformation, obj);
                    return true;
                }
            } else {
                if (!(obj instanceof C3875m1)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj).toString());
                }
                if (a(groupKey, (C3875m1) obj, target)) {
                    b(sourceInformation.getKey(), sourceInformation, obj);
                    return true;
                }
            }
        }
        return false;
    }

    private final void b(int groupKey, C3875m1 groupSourceInformation, Object child) {
        ComposeStackTraceFrame composeStackTraceFrameC = c(groupKey, groupSourceInformation, child);
        if (composeStackTraceFrameC != null) {
            this._trace.add(composeStackTraceFrameC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final n4.ComposeStackTraceFrame c(int r12, kotlin.C3875m1 r13, java.lang.Object r14) {
        /*
            r11 = this;
            r0 = 0
            if (r13 == 0) goto Le
            java.lang.String r1 = r13.getSourceInformation()
            if (r1 == 0) goto Le
            n4.y r1 = n4.z.e(r1)
            goto Lf
        Le:
            r1 = r0
        Lf:
            if (r1 == 0) goto L99
            if (r14 != 0) goto L19
            n4.d r13 = new n4.d
            r13.<init>(r12, r1, r0)
            return r13
        L19:
            java.util.ArrayList r13 = r13.f()
            r2 = 0
            if (r13 == 0) goto L8f
            int r3 = r13.size()
            r4 = r2
            r5 = r4
        L26:
            if (r4 >= r3) goto L8e
            java.lang.Object r6 = r13.get(r4)
            boolean r7 = kotlin.jvm.internal.s.e(r6, r14)
            if (r7 != 0) goto L8e
            z3.m1 r7 = r11.g(r6)
            r8 = 1
            if (r7 == 0) goto L81
            int r9 = r7.getKey()
            r10 = -127(0xffffffffffffff81, float:NaN)
            if (r9 == r10) goto L53
            int r9 = r7.getKey()
            if (r9 != 0) goto L81
            boolean r9 = r6 instanceof kotlin.C3796b
            if (r9 == 0) goto L81
            z3.b r6 = (kotlin.C3796b) r6
            int r6 = r11.d(r6)
            if (r6 != r10) goto L81
        L53:
            if (r7 == 0) goto L5a
            java.lang.String r6 = r7.getSourceInformation()
            goto L5b
        L5a:
            r6 = r0
        L5b:
            if (r6 != 0) goto L81
            if (r7 == 0) goto L8b
            java.util.ArrayList r6 = r7.f()
            if (r6 == 0) goto L8b
            int r7 = r6.size()
            r9 = r2
        L6a:
            if (r9 >= r7) goto L8b
            java.lang.Object r10 = r6.get(r9)
            z3.m1 r10 = r11.g(r10)
            if (r10 == 0) goto L7e
            boolean r10 = r11.e(r10)
            if (r10 != r8) goto L7e
            int r5 = r5 + 1
        L7e:
            int r9 = r9 + 1
            goto L6a
        L81:
            if (r7 == 0) goto L8b
            boolean r6 = r11.e(r7)
            if (r6 != r8) goto L8b
            int r5 = r5 + 1
        L8b:
            int r4 = r4 + 1
            goto L26
        L8e:
            r2 = r5
        L8f:
            n4.d r13 = new n4.d
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            r13.<init>(r12, r1, r14)
            return r13
        L99:
            n4.d r13 = new n4.d
            r13.<init>(r12, r0, r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.b.c(int, z3.m1, java.lang.Object):n4.d");
    }

    private final boolean e(C3875m1 c3875m1) {
        String sourceInformation = c3875m1.getSourceInformation();
        return sourceInformation != null && x60.r.V(sourceInformation, "C", false, 2, null);
    }

    private final C3875m1 g(Object group) {
        if (group instanceof C3796b) {
            return h((C3796b) group);
        }
        if (group instanceof C3875m1) {
            return (C3875m1) group;
        }
        throw new IllegalStateException(("Unexpected child source info " + group).toString());
    }

    public abstract int d(C3796b anchor);

    public final void f(int groupKey, Object objectKey, C3875m1 sourceInformation, Object childData) {
        if (sourceInformation != null || kotlin.jvm.internal.s.e(objectKey, InterfaceC3901q.INSTANCE.a())) {
            if (childData == null || sourceInformation == null) {
                b(groupKey, sourceInformation, null);
            } else {
                if (a(groupKey, sourceInformation, childData) || sourceInformation.getClosed()) {
                    return;
                }
                b(groupKey, sourceInformation, childData);
            }
        }
    }

    public abstract C3875m1 h(C3796b anchor);

    public final List<ComposeStackTraceFrame> i() {
        return this._trace;
    }
}
