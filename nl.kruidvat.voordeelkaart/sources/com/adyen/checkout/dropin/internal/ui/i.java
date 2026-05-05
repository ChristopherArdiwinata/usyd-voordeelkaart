package com.adyen.checkout.dropin.internal.ui;

import com.adyen.threeds2.R;
import kg.GiftCardPaymentConfirmationData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GiftCardBalanceResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/i;", "", "<init>", "()V", "a", "b", "c", "d", "Lcom/adyen/checkout/dropin/internal/ui/i$a;", "Lcom/adyen/checkout/dropin/internal/ui/i$b;", "Lcom/adyen/checkout/dropin/internal/ui/i$c;", "Lcom/adyen/checkout/dropin/internal/ui/i$d;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class i {

    /* JADX INFO: compiled from: GiftCardBalanceResult.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/i$a;", "Lcom/adyen/checkout/dropin/internal/ui/i;", "", "errorMessage", "", "reason", "", "terminateDropIn", "<init>", "(ILjava/lang/String;Z)V", "a", "I", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Z", "()Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int errorMessage;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String reason;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean terminateDropIn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i11, String reason, boolean z11) {
            super(null);
            kotlin.jvm.internal.s.i(reason, "reason");
            this.errorMessage = i11;
            this.reason = reason;
            this.terminateDropIn = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getTerminateDropIn() {
            return this.terminateDropIn;
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/i$b;", "Lcom/adyen/checkout/dropin/internal/ui/i;", "Lkg/i;", "data", "<init>", "(Lkg/i;)V", "a", "Lkg/i;", "()Lkg/i;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final GiftCardPaymentConfirmationData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(GiftCardPaymentConfirmationData data) {
            super(null);
            kotlin.jvm.internal.s.i(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final GiftCardPaymentConfirmationData getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/i$c;", "Lcom/adyen/checkout/dropin/internal/ui/i;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f13678a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/i$d;", "Lcom/adyen/checkout/dropin/internal/ui/i;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13679a = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private i() {
    }
}
