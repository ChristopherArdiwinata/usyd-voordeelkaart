package com.ovolab.asw.consumer2.utils;

import com.google.firebase.firestore.FirebaseFirestore;
import com.ovolab.asw.consumer2.app.ConsumerApp;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import sr.e;
import sr.f;
import sr.g;
import sr.j;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: AccountDeletetionUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u001a\b\u0002\u0010\f\u001a\u0014\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/AccountDeletionUtils;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;", "accountDeletionConfig", "Lkotlin/Function0;", "Ll30/j0;", "onCompletion", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onFailure", "onSuccess", "sendDeletionEmail", "(Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;Lz30/a;Lz30/l;Lz30/a;)V", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class AccountDeletionUtils {
    public static final AccountDeletionUtils INSTANCE = new AccountDeletionUtils();

    private AccountDeletionUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendDeletionEmail$default(AccountDeletionUtils accountDeletionUtils, AccountDeletionConfig accountDeletionConfig, z30.a aVar, l lVar, z30.a aVar2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        if ((i11 & 8) != 0) {
            aVar2 = null;
        }
        accountDeletionUtils.sendDeletionEmail(accountDeletionConfig, aVar, lVar, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendDeletionEmail$lambda$0(l lVar, Exception exception) {
        s.i(exception, "exception");
        if (lVar != null) {
            lVar.invoke(exception);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 sendDeletionEmail$lambda$1(z30.a aVar, Void r12) {
        if (aVar != null) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendDeletionEmail$lambda$3(z30.a aVar, j it) {
        s.i(it, "it");
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void sendDeletionEmail(AccountDeletionConfig accountDeletionConfig, final z30.a<j0> onCompletion, final l<? super Exception, j0> onFailure, final z30.a<j0> onSuccess) {
        String uid;
        LoyaltyInformation loyaltyInformation;
        LoyaltyInformation loyaltyInformation2;
        s.i(accountDeletionConfig, "accountDeletionConfig");
        ConsumerApp.Companion companion = ConsumerApp.INSTANCE;
        User user = companion.getUser();
        String cardNumber = null;
        if (user == null || (uid = user.getCustomerId()) == null) {
            User user2 = companion.getUser();
            uid = user2 != null ? user2.getUid() : null;
        }
        User user3 = companion.getUser();
        String cardNumber2 = (user3 == null || (loyaltyInformation2 = user3.getLoyaltyInformation()) == null) ? null : loyaltyInformation2.getCardNumber();
        if (uid != null && !r.q0(uid) && cardNumber2 != null && !r.q0(cardNumber2)) {
            Map mapL = r0.l(z.a("name", accountDeletionConfig.getTemplateName()), z.a("data", r0.l(z.a("customerId", uid), z.a("cardNumber", cardNumber2))));
            j<Void> jVarF = FirebaseFirestore.g().c(accountDeletionConfig.getCollection()).a(accountDeletionConfig.getDocumentPrefix() + UUID.randomUUID()).f(r0.l(z.a("to", accountDeletionConfig.getEmailTo()), z.a("template", mapL))).f(new f() { // from class: com.ovolab.asw.consumer2.utils.a
                @Override // sr.f
                public final void d(Exception exc) {
                    AccountDeletionUtils.sendDeletionEmail$lambda$0(onFailure, exc);
                }
            });
            final l lVar = new l() { // from class: com.ovolab.asw.consumer2.utils.b
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return AccountDeletionUtils.sendDeletionEmail$lambda$1(onSuccess, (Void) obj);
                }
            };
            jVarF.h(new g() { // from class: com.ovolab.asw.consumer2.utils.c
                @Override // sr.g
                public final void a(Object obj) {
                    lVar.invoke(obj);
                }
            }).d(new e() { // from class: com.ovolab.asw.consumer2.utils.d
                @Override // sr.e
                public final void a(j jVar) {
                    AccountDeletionUtils.sendDeletionEmail$lambda$3(onCompletion, jVar);
                }
            });
            return;
        }
        if (onFailure != null) {
            User user4 = companion.getUser();
            String customerId = user4 != null ? user4.getCustomerId() : null;
            User user5 = companion.getUser();
            String uid2 = user5 != null ? user5.getUid() : null;
            User user6 = companion.getUser();
            if (user6 != null && (loyaltyInformation = user6.getLoyaltyInformation()) != null) {
                cardNumber = loyaltyInformation.getCardNumber();
            }
            onFailure.invoke(new MissingUserDataException(customerId, uid2, cardNumber));
        }
    }
}
