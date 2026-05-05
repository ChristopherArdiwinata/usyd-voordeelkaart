package com.adyen.checkout.dropin;

import com.adyen.threeds2.R;
import eg.ErrorDialog;
import eg.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DropInServiceResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/adyen/checkout/dropin/d;", "Leg/c;", "<init>", "()V", "a", "b", "Lcom/adyen/checkout/dropin/d$a;", "Lcom/adyen/checkout/dropin/d$b;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d extends eg.c {

    /* JADX INFO: compiled from: DropInServiceResult.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adyen/checkout/dropin/d$a;", "Lcom/adyen/checkout/dropin/d;", "Leg/g;", "Leg/h;", "errorDialog", "", "reason", "", "dismissDropIn", "<init>", "(Leg/h;Ljava/lang/String;Z)V", "a", "Leg/h;", "()Leg/h;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Z", "()Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ErrorDialog errorDialog;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String reason;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean dismissDropIn;

        public /* synthetic */ a(ErrorDialog errorDialog, String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(errorDialog, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? false : z11);
        }

        @Override // eg.g
        /* JADX INFO: renamed from: a, reason: from getter */
        public ErrorDialog getErrorDialog() {
            return this.errorDialog;
        }

        @Override // eg.g
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getReason() {
            return this.reason;
        }

        @Override // eg.g
        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getDismissDropIn() {
            return this.dismissDropIn;
        }

        public a(ErrorDialog errorDialog, String str, boolean z11) {
            super(null);
            this.errorDialog = errorDialog;
            this.reason = str;
            this.dismissDropIn = z11;
        }
    }

    /* JADX INFO: compiled from: DropInServiceResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/adyen/checkout/dropin/d$b;", "Lcom/adyen/checkout/dropin/d;", "", "id", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String id2) {
            super(null);
            s.i(id2, "id");
            this.id = id2;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
        super(null);
    }
}
