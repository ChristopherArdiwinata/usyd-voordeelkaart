package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface t1 extends IInterface {
    void beginAdUnitExposure(String str, long j11) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j11) throws RemoteException;

    void endAdUnitExposure(String str, long j11) throws RemoteException;

    void generateEventId(w1 w1Var) throws RemoteException;

    void getAppInstanceId(w1 w1Var) throws RemoteException;

    void getCachedAppInstanceId(w1 w1Var) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, w1 w1Var) throws RemoteException;

    void getCurrentScreenClass(w1 w1Var) throws RemoteException;

    void getCurrentScreenName(w1 w1Var) throws RemoteException;

    void getGmpAppId(w1 w1Var) throws RemoteException;

    void getMaxUserProperties(String str, w1 w1Var) throws RemoteException;

    void getSessionId(w1 w1Var) throws RemoteException;

    void getTestFlag(w1 w1Var, int i11) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z11, w1 w1Var) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(sq.b bVar, f2 f2Var, long j11) throws RemoteException;

    void isDataCollectionEnabled(w1 w1Var) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, w1 w1Var, long j11) throws RemoteException;

    void logHealthData(int i11, String str, sq.b bVar, sq.b bVar2, sq.b bVar3) throws RemoteException;

    void onActivityCreated(sq.b bVar, Bundle bundle, long j11) throws RemoteException;

    void onActivityCreatedByScionActivityInfo(h2 h2Var, Bundle bundle, long j11) throws RemoteException;

    void onActivityDestroyed(sq.b bVar, long j11) throws RemoteException;

    void onActivityDestroyedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException;

    void onActivityPaused(sq.b bVar, long j11) throws RemoteException;

    void onActivityPausedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException;

    void onActivityResumed(sq.b bVar, long j11) throws RemoteException;

    void onActivityResumedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException;

    void onActivitySaveInstanceState(sq.b bVar, w1 w1Var, long j11) throws RemoteException;

    void onActivitySaveInstanceStateByScionActivityInfo(h2 h2Var, w1 w1Var, long j11) throws RemoteException;

    void onActivityStarted(sq.b bVar, long j11) throws RemoteException;

    void onActivityStartedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException;

    void onActivityStopped(sq.b bVar, long j11) throws RemoteException;

    void onActivityStoppedByScionActivityInfo(h2 h2Var, long j11) throws RemoteException;

    void performAction(Bundle bundle, w1 w1Var, long j11) throws RemoteException;

    void registerOnMeasurementEventListener(c2 c2Var) throws RemoteException;

    void resetAnalyticsData(long j11) throws RemoteException;

    void retrieveAndUploadBatches(z1 z1Var) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j11) throws RemoteException;

    void setConsent(Bundle bundle, long j11) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j11) throws RemoteException;

    void setCurrentScreen(sq.b bVar, String str, String str2, long j11) throws RemoteException;

    void setCurrentScreenByScionActivityInfo(h2 h2Var, String str, String str2, long j11) throws RemoteException;

    void setDataCollectionEnabled(boolean z11) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(c2 c2Var) throws RemoteException;

    void setInstanceIdProvider(e2 e2Var) throws RemoteException;

    void setMeasurementEnabled(boolean z11, long j11) throws RemoteException;

    void setMinimumSessionDuration(long j11) throws RemoteException;

    void setSessionTimeoutDuration(long j11) throws RemoteException;

    void setSgtmDebugInfo(Intent intent) throws RemoteException;

    void setUserId(String str, long j11) throws RemoteException;

    void setUserProperty(String str, String str2, sq.b bVar, boolean z11, long j11) throws RemoteException;

    void unregisterOnMeasurementEventListener(c2 c2Var) throws RemoteException;
}
