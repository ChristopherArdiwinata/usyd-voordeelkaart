package kc0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FormIUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/Field;", "Lc6/a0;", "a", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)I", "", "", "Ljava/util/List;", "formsFieldsForEmail", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f44089a = kotlin.collections.u.q("uid", "newEmail", "newEmailCheck");

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int a(com.ovolab.asw.consumer2.forms.models.Field r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.s.i(r7, r0)
            java.util.List<java.lang.String> r0 = kc0.k0.f44089a
            java.lang.String r1 = r7.getName()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L72
            java.util.List r0 = r7.getConstraints()
            r1 = 1
            if (r0 == 0) goto L45
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L1f
            goto L45
        L1f:
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L45
            java.lang.Object r2 = r0.next()
            com.ovolab.asw.consumer2.forms.models.constraint.Constraint r2 = (com.ovolab.asw.consumer2.forms.models.constraint.Constraint) r2
            com.ovolab.asw.consumer2.forms.models.constraint.Parameters r2 = r2.getParameters()
            java.lang.String r2 = r2.getRegex()
            if (r2 == 0) goto L23
            r3 = 2
            r4 = 0
            java.lang.String r5 = "@"
            r6 = 0
            boolean r2 = x60.r.b0(r2, r5, r6, r3, r4)
            if (r2 != r1) goto L23
            goto L72
        L45:
            java.util.List r7 = r7.getDtoFields()
            if (r7 == 0) goto L6b
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L52
            goto L6b
        L52:
            java.util.Iterator r7 = r7.iterator()
        L56:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "email"
            boolean r0 = x60.r.Z(r0, r2, r1)
            if (r0 == 0) goto L56
            goto L72
        L6b:
            c6.a0$a r7 = c6.a0.INSTANCE
            int r7 = r7.h()
            return r7
        L72:
            c6.a0$a r7 = c6.a0.INSTANCE
            int r7 = r7.c()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.k0.a(com.ovolab.asw.consumer2.forms.models.Field):int");
    }
}
