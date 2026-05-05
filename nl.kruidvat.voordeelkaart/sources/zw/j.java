package zw;

import com.adyen.threeds2.R;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import y60.b;

/* JADX INFO: compiled from: SessionsSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0013B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019R\u0011\u0010\r\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, d2 = {"Lzw/j;", "", "Lzw/o;", "localOverrideSettings", "remoteSettings", "<init>", "(Lzw/o;Lzw/o;)V", "", "samplingRate", "", "d", "(D)Z", "Ly60/b;", "sessionRestartTimeout", "e", "(J)Z", "Ll30/j0;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lzw/o;", "b", "c", "()Z", "sessionsEnabled", "()D", "()J", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o localOverrideSettings;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o remoteSettings;

    /* JADX INFO: compiled from: SessionsSettings.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless, R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "updateSettings")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f93671b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93673d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93671b = obj;
            this.f93673d |= Integer.MIN_VALUE;
            return j.this.f(this);
        }
    }

    @Inject
    public j(o localOverrideSettings, o remoteSettings) {
        s.i(localOverrideSettings, "localOverrideSettings");
        s.i(remoteSettings, "remoteSettings");
        this.localOverrideSettings = localOverrideSettings;
        this.remoteSettings = remoteSettings;
    }

    private final boolean d(double samplingRate) {
        return 0.0d <= samplingRate && samplingRate <= 1.0d;
    }

    private final boolean e(long sessionRestartTimeout) {
        return y60.b.N(sessionRestartTimeout) && y60.b.H(sessionRestartTimeout);
    }

    public final double a() {
        Double dC = this.localOverrideSettings.c();
        if (dC != null) {
            double dDoubleValue = dC.doubleValue();
            if (d(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dC2 = this.remoteSettings.c();
        if (dC2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dC2.doubleValue();
        if (d(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    public final long b() {
        y60.b bVarB = this.localOverrideSettings.b();
        if (bVarB != null) {
            long rawValue = bVarB.getRawValue();
            if (e(rawValue)) {
                return rawValue;
            }
        }
        y60.b bVarB2 = this.remoteSettings.b();
        if (bVarB2 != null) {
            long rawValue2 = bVarB2.getRawValue();
            if (e(rawValue2)) {
                return rawValue2;
            }
        }
        b.Companion companion = y60.b.INSTANCE;
        return y60.d.C(30, y60.e.MINUTES);
    }

    public final boolean c() {
        Boolean boolA = this.localOverrideSettings.a();
        if (boolA != null) {
            return boolA.booleanValue();
        }
        Boolean boolA2 = this.remoteSettings.a();
        if (boolA2 != null) {
            return boolA2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.d(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zw.j.b
            if (r0 == 0) goto L13
            r0 = r6
            zw.j$b r0 = (zw.j.b) r0
            int r1 = r0.f93673d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f93673d = r1
            goto L18
        L13:
            zw.j$b r0 = new zw.j$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f93671b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f93673d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.f93670a
            zw.j r2 = (zw.j) r2
            l30.v.b(r6)
            goto L4d
        L3c:
            l30.v.b(r6)
            zw.o r6 = r5.localOverrideSettings
            r0.f93670a = r5
            r0.f93673d = r4
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            zw.o r6 = r2.remoteSettings
            r2 = 0
            r0.f93670a = r2
            r0.f93673d = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zw.j.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
