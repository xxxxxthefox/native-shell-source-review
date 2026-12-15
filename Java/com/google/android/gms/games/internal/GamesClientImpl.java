package com.google.android.gms.games.internal;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.zza;
import com.google.android.gms.common.api.zzb;
import com.google.android.gms.common.api.zzc;
import com.google.android.gms.common.api.zze;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.common.internal.zzk;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.GameBuffer;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.GamesMetadata;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.android.gms.games.Notifications;
import com.google.android.gms.games.OnNearbyPlayerDetectedListener;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerBuffer;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.Players;
import com.google.android.gms.games.achievement.AchievementBuffer;
import com.google.android.gms.games.achievement.Achievements;
import com.google.android.gms.games.appcontent.AppContents;
import com.google.android.gms.games.event.EventBuffer;
import com.google.android.gms.games.event.Events;
import com.google.android.gms.games.internal.constants.RequestType;
import com.google.android.gms.games.internal.events.EventIncrementCache;
import com.google.android.gms.games.internal.events.EventIncrementManager;
import com.google.android.gms.games.internal.experience.ExperienceEventBuffer;
import com.google.android.gms.games.internal.game.Acls;
import com.google.android.gms.games.internal.game.ExtendedGameBuffer;
import com.google.android.gms.games.internal.game.GameInstanceBuffer;
import com.google.android.gms.games.internal.game.GameSearchSuggestionBuffer;
import com.google.android.gms.games.internal.request.RequestUpdateOutcomes;
import com.google.android.gms.games.leaderboard.Leaderboard;
import com.google.android.gms.games.leaderboard.LeaderboardBuffer;
import com.google.android.gms.games.leaderboard.LeaderboardEntity;
import com.google.android.gms.games.leaderboard.LeaderboardScore;
import com.google.android.gms.games.leaderboard.LeaderboardScoreBuffer;
import com.google.android.gms.games.leaderboard.LeaderboardScoreEntity;
import com.google.android.gms.games.leaderboard.Leaderboards;
import com.google.android.gms.games.leaderboard.ScoreSubmissionData;
import com.google.android.gms.games.multiplayer.Invitation;
import com.google.android.gms.games.multiplayer.InvitationBuffer;
import com.google.android.gms.games.multiplayer.Invitations;
import com.google.android.gms.games.multiplayer.OnInvitationReceivedListener;
import com.google.android.gms.games.multiplayer.ParticipantResult;
import com.google.android.gms.games.multiplayer.realtime.RealTimeMessage;
import com.google.android.gms.games.multiplayer.realtime.RealTimeMessageReceivedListener;
import com.google.android.gms.games.multiplayer.realtime.RealTimeMultiplayer;
import com.google.android.gms.games.multiplayer.realtime.Room;
import com.google.android.gms.games.multiplayer.realtime.RoomBuffer;
import com.google.android.gms.games.multiplayer.realtime.RoomConfig;
import com.google.android.gms.games.multiplayer.realtime.RoomEntity;
import com.google.android.gms.games.multiplayer.realtime.RoomStatusUpdateListener;
import com.google.android.gms.games.multiplayer.realtime.RoomUpdateListener;
import com.google.android.gms.games.multiplayer.turnbased.LoadMatchesResponse;
import com.google.android.gms.games.multiplayer.turnbased.OnTurnBasedMatchUpdateReceivedListener;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatch;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatchBuffer;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatchConfig;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMultiplayer;
import com.google.android.gms.games.quest.Milestone;
import com.google.android.gms.games.quest.Quest;
import com.google.android.gms.games.quest.QuestBuffer;
import com.google.android.gms.games.quest.QuestEntity;
import com.google.android.gms.games.quest.QuestUpdateListener;
import com.google.android.gms.games.quest.Quests;
import com.google.android.gms.games.request.GameRequest;
import com.google.android.gms.games.request.GameRequestBuffer;
import com.google.android.gms.games.request.OnRequestReceivedListener;
import com.google.android.gms.games.request.Requests;
import com.google.android.gms.games.snapshot.Snapshot;
import com.google.android.gms.games.snapshot.SnapshotContents;
import com.google.android.gms.games.snapshot.SnapshotContentsEntity;
import com.google.android.gms.games.snapshot.SnapshotEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadata;
import com.google.android.gms.games.snapshot.SnapshotMetadataBuffer;
import com.google.android.gms.games.snapshot.SnapshotMetadataChange;
import com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataEntity;
import com.google.android.gms.games.snapshot.Snapshots;
import com.google.android.gms.internal.zzvc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class GamesClientImpl extends zzk<IGamesService> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    EventIncrementManager zzadP;
    private final String zzadQ;
    private PlayerEntity zzadR;
    private GameEntity zzadS;
    private final PopupManager zzadT;
    private boolean zzadU;
    private final Binder zzadV;
    private final long zzadW;
    private final Games.GamesOptions zzadX;

    private static abstract class AbstractPeerStatusNotifier extends AbstractRoomStatusNotifier {
        private final ArrayList<String> zzadZ;

        AbstractPeerStatusNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder);
            this.zzadZ = new ArrayList<>();
            for (String str : participantIds) {
                this.zzadZ.add(str);
            }
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room) {
            zza(roomStatusUpdateListener, room, this.zzadZ);
        }

        protected abstract void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList);
    }

    private static abstract class AbstractRoomNotifier extends zzb<RoomUpdateListener> {
        AbstractRoomNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.zzb
        public void zza(RoomUpdateListener roomUpdateListener, DataHolder dataHolder) {
            zza(roomUpdateListener, GamesClientImpl.zzR(dataHolder), dataHolder.getStatusCode());
        }

        protected abstract void zza(RoomUpdateListener roomUpdateListener, Room room, int i);
    }

    private static abstract class AbstractRoomStatusNotifier extends zzb<RoomStatusUpdateListener> {
        AbstractRoomStatusNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.zzb
        public void zza(RoomStatusUpdateListener roomStatusUpdateListener, DataHolder dataHolder) {
            zza(roomStatusUpdateListener, GamesClientImpl.zzR(dataHolder));
        }

        protected abstract void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room);
    }

    private static final class AcceptQuestResultImpl extends GamesDataHolderResult implements Quests.AcceptQuestResult {
        private final Quest zzaea;

        AcceptQuestResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            QuestBuffer questBuffer = new QuestBuffer(dataHolder);
            try {
                if (questBuffer.getCount() > 0) {
                    this.zzaea = new QuestEntity(questBuffer.get(0));
                } else {
                    this.zzaea = null;
                }
            } finally {
                questBuffer.release();
            }
        }

        @Override // com.google.android.gms.games.quest.Quests.AcceptQuestResult
        public Quest getQuest() {
            return this.zzaea;
        }
    }

    private static final class AchievementUpdatedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Achievements.UpdateAchievementResult> zzHa;

        AchievementUpdatedBinderCallback(zza.zzb<Achievements.UpdateAchievementResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzf(int i, String str) {
            this.zzHa.zzd(new UpdateAchievementResultImpl(i, str));
        }
    }

    private static final class AchievementsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Achievements.LoadAchievementsResult> zzHa;

        AchievementsLoadedBinderCallback(zza.zzb<Achievements.LoadAchievementsResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzc(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadAchievementsResultImpl(dataHolder));
        }
    }

    private static final class AppContentLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<AppContents.LoadAppContentResult> zzaeb;

        public AppContentLoadedBinderCallbacks(zza.zzb<AppContents.LoadAppContentResult> resultHolder) {
            this.zzaeb = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(DataHolder[] dataHolderArr) {
            this.zzaeb.zzd(new LoadAppContentsResultImpl(dataHolderArr));
        }
    }

    private static final class CancelMatchResultImpl implements TurnBasedMultiplayer.CancelMatchResult {
        private final Status zzHb;
        private final String zzaec;

        CancelMatchResultImpl(Status status, String externalMatchId) {
            this.zzHb = status;
            this.zzaec = externalMatchId;
        }

        @Override // com.google.android.gms.games.multiplayer.turnbased.TurnBasedMultiplayer.CancelMatchResult
        public String getMatchId() {
            return this.zzaec;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class ClaimMilestoneResultImpl extends GamesDataHolderResult implements Quests.ClaimMilestoneResult {
        private final Quest zzaea;
        private final Milestone zzaed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ClaimMilestoneResultImpl(DataHolder dataHolder, String milestoneId) {
            super(dataHolder);
            QuestBuffer questBuffer = new QuestBuffer(dataHolder);
            try {
                if (questBuffer.getCount() > 0) {
                    this.zzaea = new QuestEntity(questBuffer.get(0));
                    List<Milestone> listZzoZ = this.zzaea.zzoZ();
                    int size = listZzoZ.size();
                    for (int i = 0; i < size; i++) {
                        if (listZzoZ.get(i).getMilestoneId().equals(milestoneId)) {
                            this.zzaed = listZzoZ.get(i);
                            questBuffer.release();
                            return;
                        }
                    }
                    this.zzaed = null;
                } else {
                    this.zzaed = null;
                    this.zzaea = null;
                }
                questBuffer.release();
            } catch (Throwable th) {
                questBuffer.release();
                throw th;
            }
        }

        @Override // com.google.android.gms.games.quest.Quests.ClaimMilestoneResult
        public Milestone getMilestone() {
            return this.zzaed;
        }

        @Override // com.google.android.gms.games.quest.Quests.ClaimMilestoneResult
        public Quest getQuest() {
            return this.zzaea;
        }
    }

    private static final class CommitSnapshotResultImpl extends GamesDataHolderResult implements Snapshots.CommitSnapshotResult {
        private final SnapshotMetadata zzaee;

        CommitSnapshotResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            SnapshotMetadataBuffer snapshotMetadataBuffer = new SnapshotMetadataBuffer(dataHolder);
            try {
                if (snapshotMetadataBuffer.getCount() > 0) {
                    this.zzaee = new SnapshotMetadataEntity(snapshotMetadataBuffer.get(0));
                } else {
                    this.zzaee = null;
                }
            } finally {
                snapshotMetadataBuffer.release();
            }
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.CommitSnapshotResult
        public SnapshotMetadata getSnapshotMetadata() {
            return this.zzaee;
        }
    }

    private static final class ConnectedToRoomNotifier extends AbstractRoomStatusNotifier {
        ConnectedToRoomNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomStatusNotifier
        public void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room) {
            roomStatusUpdateListener.onConnectedToRoom(room);
        }
    }

    private static final class ContactSettingLoadResultImpl extends GamesDataHolderResult implements Notifications.ContactSettingLoadResult {
        ContactSettingLoadResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class ContactSettingsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Notifications.ContactSettingLoadResult> zzHa;

        ContactSettingsLoadedBinderCallback(zza.zzb<Notifications.ContactSettingLoadResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzD(DataHolder dataHolder) {
            this.zzHa.zzd(new ContactSettingLoadResultImpl(dataHolder));
        }
    }

    private static final class ContactSettingsUpdatedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Status> zzHa;

        ContactSettingsUpdatedBinderCallback(zza.zzb<Status> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzey(int i) {
            this.zzHa.zzd(GamesStatusCodes.zzep(i));
        }
    }

    private static final class DeleteSnapshotResultImpl implements Snapshots.DeleteSnapshotResult {
        private final Status zzHb;
        private final String zzaef;

        DeleteSnapshotResultImpl(int statusCode, String snapshotId) {
            this.zzHb = GamesStatusCodes.zzep(statusCode);
            this.zzaef = snapshotId;
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.DeleteSnapshotResult
        public String getSnapshotId() {
            return this.zzaef;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class DisconnectedFromRoomNotifier extends AbstractRoomStatusNotifier {
        DisconnectedFromRoomNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomStatusNotifier
        public void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room) {
            roomStatusUpdateListener.onDisconnectedFromRoom(room);
        }
    }

    private static final class EventsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Events.LoadEventsResult> zzHa;

        EventsLoadedBinderCallback(zza.zzb<Events.LoadEventsResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzd(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadEventResultImpl(dataHolder));
        }
    }

    private static final class ExtendedGamesLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzHa;

        ExtendedGamesLoadedBinderCallback(zza.zzb<GamesMetadata.LoadExtendedGamesResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzj(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadExtendedGamesResultImpl(dataHolder));
        }
    }

    private class GameClientEventIncrementCache extends EventIncrementCache {
        public GameClientEventIncrementCache() {
            super(GamesClientImpl.this.getContext().getMainLooper(), 1000);
        }

        @Override // com.google.android.gms.games.internal.events.EventIncrementCache
        protected void zzs(String str, int i) {
            try {
                if (GamesClientImpl.this.isConnected()) {
                    GamesClientImpl.this.zzjb().zzp(str, i);
                } else {
                    GamesLog.zzs("GamesClientImpl", "Unable to increment event " + str + " by " + i + " because the games client is no longer connected");
                }
            } catch (RemoteException e) {
                GamesLog.zzr("GamesClientImpl", "service died");
            }
        }
    }

    private static final class GameInstancesLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<GamesMetadata.LoadGameInstancesResult> zzHa;

        GameInstancesLoadedBinderCallback(zza.zzb<GamesMetadata.LoadGameInstancesResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzk(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadGameInstancesResultImpl(dataHolder));
        }
    }

    private static final class GameMuteStatusChangeResultImpl implements Notifications.GameMuteStatusChangeResult {
        private final Status zzHb;
        private final String zzaeg;
        private final boolean zzaeh;

        public GameMuteStatusChangeResultImpl(int statusCode, String externalGameId, boolean isMuted) {
            this.zzHb = GamesStatusCodes.zzep(statusCode);
            this.zzaeg = externalGameId;
            this.zzaeh = isMuted;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class GameMuteStatusChangedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Notifications.GameMuteStatusChangeResult> zzHa;

        GameMuteStatusChangedBinderCallback(zza.zzb<Notifications.GameMuteStatusChangeResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(int i, String str, boolean z) {
            this.zzHa.zzd(new GameMuteStatusChangeResultImpl(i, str, z));
        }
    }

    private static final class GameMuteStatusLoadResultImpl implements Notifications.GameMuteStatusLoadResult {
        private final Status zzHb;
        private final String zzaeg;
        private final boolean zzaeh;

        public GameMuteStatusLoadResultImpl(DataHolder dataHolder) {
            try {
                this.zzHb = GamesStatusCodes.zzep(dataHolder.getStatusCode());
                if (dataHolder.getCount() > 0) {
                    this.zzaeg = dataHolder.zzc("external_game_id", 0, 0);
                    this.zzaeh = dataHolder.zzd("muted", 0, 0);
                } else {
                    this.zzaeg = null;
                    this.zzaeh = false;
                }
            } finally {
                dataHolder.close();
            }
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class GameMuteStatusLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Notifications.GameMuteStatusLoadResult> zzHa;

        GameMuteStatusLoadedBinderCallback(zza.zzb<Notifications.GameMuteStatusLoadResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzB(DataHolder dataHolder) {
            this.zzHa.zzd(new GameMuteStatusLoadResultImpl(dataHolder));
        }
    }

    private static final class GameSearchSuggestionsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<GamesMetadata.LoadGameSearchSuggestionsResult> zzHa;

        GameSearchSuggestionsLoadedBinderCallback(zza.zzb<GamesMetadata.LoadGameSearchSuggestionsResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzl(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadGameSearchSuggestionsResultImpl(dataHolder));
        }
    }

    private static abstract class GamesDataHolderResult extends zzc {
        protected GamesDataHolderResult(DataHolder dataHolder) {
            super(dataHolder, GamesStatusCodes.zzep(dataHolder.getStatusCode()));
        }
    }

    private static final class GamesLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<GamesMetadata.LoadGamesResult> zzHa;

        GamesLoadedBinderCallback(zza.zzb<GamesMetadata.LoadGamesResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzi(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadGamesResultImpl(dataHolder));
        }
    }

    private static final class InboxCountResultImpl implements Notifications.InboxCountResult {
        private final Status zzHb;
        private final Bundle zzaei;

        InboxCountResultImpl(Status status, Bundle inboxCounts) {
            this.zzHb = status;
            this.zzaei = inboxCounts;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class InboxCountsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Notifications.InboxCountResult> zzHa;

        InboxCountsLoadedBinderCallback(zza.zzb<Notifications.InboxCountResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzh(int i, Bundle bundle) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzHa.zzd(new InboxCountResultImpl(GamesStatusCodes.zzep(i), bundle));
        }
    }

    private static final class InitiateMatchResultImpl extends TurnBasedMatchResult implements TurnBasedMultiplayer.InitiateMatchResult {
        InitiateMatchResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class InvitationReceivedBinderCallback extends AbstractGamesCallbacks {
        private final zze<OnInvitationReceivedListener> zzTW;

        InvitationReceivedBinderCallback(zze<OnInvitationReceivedListener> listener) {
            this.zzTW = listener;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onInvitationRemoved(String invitationId) {
            this.zzTW.zza(new InvitationRemovedNotifier(invitationId));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzn(DataHolder dataHolder) {
            InvitationBuffer invitationBuffer = new InvitationBuffer(dataHolder);
            try {
                Invitation invitationFreeze = invitationBuffer.getCount() > 0 ? invitationBuffer.get(0).freeze() : null;
                invitationBuffer.release();
                if (invitationFreeze != null) {
                    this.zzTW.zza(new InvitationReceivedNotifier(invitationFreeze));
                }
            } catch (Throwable th) {
                invitationBuffer.release();
                throw th;
            }
        }
    }

    private static final class InvitationReceivedNotifier implements zze.zzb<OnInvitationReceivedListener> {
        private final Invitation zzaej;

        InvitationReceivedNotifier(Invitation invitation) {
            this.zzaej = invitation;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnInvitationReceivedListener onInvitationReceivedListener) {
            onInvitationReceivedListener.onInvitationReceived(this.zzaej);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class InvitationRemovedNotifier implements zze.zzb<OnInvitationReceivedListener> {
        private final String zzaek;

        InvitationRemovedNotifier(String invitationId) {
            this.zzaek = invitationId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnInvitationReceivedListener onInvitationReceivedListener) {
            onInvitationReceivedListener.onInvitationRemoved(this.zzaek);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class InvitationsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Invitations.LoadInvitationsResult> zzHa;

        InvitationsLoadedBinderCallback(zza.zzb<Invitations.LoadInvitationsResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzm(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadInvitationsResultImpl(dataHolder));
        }
    }

    private static final class JoinedRoomNotifier extends AbstractRoomNotifier {
        public JoinedRoomNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomNotifier
        public void zza(RoomUpdateListener roomUpdateListener, Room room, int i) {
            roomUpdateListener.onJoinedRoom(i, room);
        }
    }

    private static final class LeaderboardMetadataResultImpl extends GamesDataHolderResult implements Leaderboards.LeaderboardMetadataResult {
        private final LeaderboardBuffer zzael;

        LeaderboardMetadataResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzael = new LeaderboardBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.leaderboard.Leaderboards.LeaderboardMetadataResult
        public LeaderboardBuffer getLeaderboards() {
            return this.zzael;
        }
    }

    private static final class LeaderboardScoresLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Leaderboards.LoadScoresResult> zzHa;

        LeaderboardScoresLoadedBinderCallback(zza.zzb<Leaderboards.LoadScoresResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(DataHolder dataHolder, DataHolder dataHolder2) {
            this.zzHa.zzd(new LoadScoresResultImpl(dataHolder, dataHolder2));
        }
    }

    private static final class LeaderboardsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Leaderboards.LeaderboardMetadataResult> zzHa;

        LeaderboardsLoadedBinderCallback(zza.zzb<Leaderboards.LeaderboardMetadataResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zze(DataHolder dataHolder) {
            this.zzHa.zzd(new LeaderboardMetadataResultImpl(dataHolder));
        }
    }

    private static final class LeaveMatchResultImpl extends TurnBasedMatchResult implements TurnBasedMultiplayer.LeaveMatchResult {
        LeaveMatchResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class LeftRoomNotifier implements zze.zzb<RoomUpdateListener> {
        private final int zzLs;
        private final String zzaem;

        LeftRoomNotifier(int statusCode, String roomId) {
            this.zzLs = statusCode;
            this.zzaem = roomId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(RoomUpdateListener roomUpdateListener) {
            roomUpdateListener.onLeftRoom(this.zzLs, this.zzaem);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class LoadAchievementsResultImpl extends GamesDataHolderResult implements Achievements.LoadAchievementsResult {
        private final AchievementBuffer zzaen;

        LoadAchievementsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaen = new AchievementBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.achievement.Achievements.LoadAchievementsResult
        public AchievementBuffer getAchievements() {
            return this.zzaen;
        }
    }

    private static final class LoadAclResultImpl extends GamesDataHolderResult implements Acls.LoadAclResult {
        LoadAclResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class LoadAppContentsResultImpl extends GamesDataHolderResult implements AppContents.LoadAppContentResult {
        private final ArrayList<DataHolder> zzaeo;

        LoadAppContentsResultImpl(DataHolder[] appContentData) {
            super(appContentData[0]);
            this.zzaeo = new ArrayList<>(Arrays.asList(appContentData));
        }
    }

    private static final class LoadEventResultImpl extends GamesDataHolderResult implements Events.LoadEventsResult {
        private final EventBuffer zzaep;

        LoadEventResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaep = new EventBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.event.Events.LoadEventsResult
        public EventBuffer getEvents() {
            return this.zzaep;
        }
    }

    private static final class LoadExtendedGamesResultImpl extends GamesDataHolderResult implements GamesMetadata.LoadExtendedGamesResult {
        private final ExtendedGameBuffer zzaeq;

        LoadExtendedGamesResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaeq = new ExtendedGameBuffer(dataHolder);
        }
    }

    private static final class LoadGameInstancesResultImpl extends GamesDataHolderResult implements GamesMetadata.LoadGameInstancesResult {
        private final GameInstanceBuffer zzaer;

        LoadGameInstancesResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaer = new GameInstanceBuffer(dataHolder);
        }
    }

    private static final class LoadGameSearchSuggestionsResultImpl extends GamesDataHolderResult implements GamesMetadata.LoadGameSearchSuggestionsResult {
        private final GameSearchSuggestionBuffer zzaes;

        LoadGameSearchSuggestionsResultImpl(DataHolder data) {
            super(data);
            this.zzaes = new GameSearchSuggestionBuffer(data);
        }
    }

    private static final class LoadGamesResultImpl extends GamesDataHolderResult implements GamesMetadata.LoadGamesResult {
        private final GameBuffer zzaet;

        LoadGamesResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaet = new GameBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.GamesMetadata.LoadGamesResult
        public GameBuffer getGames() {
            return this.zzaet;
        }
    }

    private static final class LoadInvitationsResultImpl extends GamesDataHolderResult implements Invitations.LoadInvitationsResult {
        private final InvitationBuffer zzaeu;

        LoadInvitationsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaeu = new InvitationBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.multiplayer.Invitations.LoadInvitationsResult
        public InvitationBuffer getInvitations() {
            return this.zzaeu;
        }
    }

    private static final class LoadMatchResultImpl extends TurnBasedMatchResult implements TurnBasedMultiplayer.LoadMatchResult {
        LoadMatchResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class LoadMatchesResultImpl implements TurnBasedMultiplayer.LoadMatchesResult {
        private final Status zzHb;
        private final LoadMatchesResponse zzaev;

        LoadMatchesResultImpl(Status status, Bundle matchData) {
            this.zzHb = status;
            this.zzaev = new LoadMatchesResponse(matchData);
        }

        @Override // com.google.android.gms.games.multiplayer.turnbased.TurnBasedMultiplayer.LoadMatchesResult
        public LoadMatchesResponse getMatches() {
            return this.zzaev;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }

        @Override // com.google.android.gms.common.api.Releasable
        public void release() {
            this.zzaev.release();
        }
    }

    private static final class LoadOwnerCoverPhotoUrisResultImpl implements Players.LoadOwnerCoverPhotoUrisResult {
        private final Bundle zzGK;
        private final Status zzHb;

        LoadOwnerCoverPhotoUrisResultImpl(int statusCode, Bundle bundle) {
            this.zzHb = GamesStatusCodes.zzep(statusCode);
            this.zzGK = bundle;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class LoadPlayerScoreResultImpl extends GamesDataHolderResult implements Leaderboards.LoadPlayerScoreResult {
        private final LeaderboardScoreEntity zzaew;

        LoadPlayerScoreResultImpl(DataHolder scoreHolder) {
            super(scoreHolder);
            LeaderboardScoreBuffer leaderboardScoreBuffer = new LeaderboardScoreBuffer(scoreHolder);
            try {
                if (leaderboardScoreBuffer.getCount() > 0) {
                    this.zzaew = (LeaderboardScoreEntity) leaderboardScoreBuffer.get(0).freeze();
                } else {
                    this.zzaew = null;
                }
            } finally {
                leaderboardScoreBuffer.release();
            }
        }

        @Override // com.google.android.gms.games.leaderboard.Leaderboards.LoadPlayerScoreResult
        public LeaderboardScore getScore() {
            return this.zzaew;
        }
    }

    private static final class LoadPlayersResultImpl extends GamesDataHolderResult implements Players.LoadPlayersResult {
        private final PlayerBuffer zzaex;

        LoadPlayersResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaex = new PlayerBuffer(dataHolder);
        }

        @Override // com.google.android.gms.games.Players.LoadPlayersResult
        public PlayerBuffer getPlayers() {
            return this.zzaex;
        }
    }

    private static final class LoadProfileSettingsResultImpl extends GamesDataHolderResult implements Players.LoadProfileSettingsResult {
        private final boolean zzadM;
        private final boolean zzaey;

        LoadProfileSettingsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            try {
                if (dataHolder.getCount() > 0) {
                    int iZzax = dataHolder.zzax(0);
                    this.zzadM = dataHolder.zzd("profile_visible", 0, iZzax);
                    this.zzaey = dataHolder.zzd("profile_visibility_explicitly_set", 0, iZzax);
                } else {
                    this.zzadM = true;
                    this.zzaey = false;
                }
            } finally {
                dataHolder.close();
            }
        }

        @Override // com.google.android.gms.common.api.zzc, com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }

        @Override // com.google.android.gms.games.Players.LoadProfileSettingsResult
        public boolean isProfileVisible() {
            return this.zzadM;
        }

        @Override // com.google.android.gms.games.Players.LoadProfileSettingsResult
        public boolean isVisibilityExplicitlySet() {
            return this.zzaey;
        }
    }

    private static final class LoadQuestsResultImpl extends GamesDataHolderResult implements Quests.LoadQuestsResult {
        private final DataHolder zzMd;

        LoadQuestsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzMd = dataHolder;
        }

        @Override // com.google.android.gms.games.quest.Quests.LoadQuestsResult
        public QuestBuffer getQuests() {
            return new QuestBuffer(this.zzMd);
        }
    }

    private static final class LoadRequestSummariesResultImpl extends GamesDataHolderResult implements Requests.LoadRequestSummariesResult {
        LoadRequestSummariesResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class LoadRequestsResultImpl implements Requests.LoadRequestsResult {
        private final Status zzHb;
        private final Bundle zzaez;

        LoadRequestsResultImpl(Status status, Bundle requestData) {
            this.zzHb = status;
            this.zzaez = requestData;
        }

        @Override // com.google.android.gms.games.request.Requests.LoadRequestsResult
        public GameRequestBuffer getRequests(int requestType) {
            String strZzeJ = RequestType.zzeJ(requestType);
            if (this.zzaez.containsKey(strZzeJ)) {
                return new GameRequestBuffer((DataHolder) this.zzaez.get(strZzeJ));
            }
            return null;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }

        @Override // com.google.android.gms.common.api.Releasable
        public void release() {
            Iterator<String> it = this.zzaez.keySet().iterator();
            while (it.hasNext()) {
                DataHolder dataHolder = (DataHolder) this.zzaez.getParcelable(it.next());
                if (dataHolder != null) {
                    dataHolder.close();
                }
            }
        }
    }

    private static final class LoadScoresResultImpl extends GamesDataHolderResult implements Leaderboards.LoadScoresResult {
        private final LeaderboardEntity zzaeA;
        private final LeaderboardScoreBuffer zzaeB;

        LoadScoresResultImpl(DataHolder leaderboard, DataHolder scores) {
            super(scores);
            LeaderboardBuffer leaderboardBuffer = new LeaderboardBuffer(leaderboard);
            try {
                if (leaderboardBuffer.getCount() > 0) {
                    this.zzaeA = (LeaderboardEntity) leaderboardBuffer.get(0).freeze();
                } else {
                    this.zzaeA = null;
                }
                leaderboardBuffer.release();
                this.zzaeB = new LeaderboardScoreBuffer(scores);
            } catch (Throwable th) {
                leaderboardBuffer.release();
                throw th;
            }
        }

        @Override // com.google.android.gms.games.leaderboard.Leaderboards.LoadScoresResult
        public Leaderboard getLeaderboard() {
            return this.zzaeA;
        }

        @Override // com.google.android.gms.games.leaderboard.Leaderboards.LoadScoresResult
        public LeaderboardScoreBuffer getScores() {
            return this.zzaeB;
        }
    }

    private static final class LoadSnapshotsResultImpl extends GamesDataHolderResult implements Snapshots.LoadSnapshotsResult {
        LoadSnapshotsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.LoadSnapshotsResult
        public SnapshotMetadataBuffer getSnapshots() {
            return new SnapshotMetadataBuffer(this.zzMd);
        }
    }

    private static final class LoadXpForGameCategoriesResultImpl implements Players.LoadXpForGameCategoriesResult {
        private final Status zzHb;
        private final List<String> zzaeC;
        private final Bundle zzaeD;

        LoadXpForGameCategoriesResultImpl(Status status, Bundle xpData) {
            this.zzHb = status;
            this.zzaeC = xpData.getStringArrayList("game_category_list");
            this.zzaeD = xpData;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class LoadXpStreamResultImpl extends GamesDataHolderResult implements Players.LoadXpStreamResult {
        private final ExperienceEventBuffer zzaeE;

        LoadXpStreamResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzaeE = new ExperienceEventBuffer(dataHolder);
        }
    }

    private static final class MatchRemovedNotifier implements zze.zzb<OnTurnBasedMatchUpdateReceivedListener> {
        private final String zzaeF;

        MatchRemovedNotifier(String matchId) {
            this.zzaeF = matchId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnTurnBasedMatchUpdateReceivedListener onTurnBasedMatchUpdateReceivedListener) {
            onTurnBasedMatchUpdateReceivedListener.onTurnBasedMatchRemoved(this.zzaeF);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class MatchUpdateReceivedBinderCallback extends AbstractGamesCallbacks {
        private final zze<OnTurnBasedMatchUpdateReceivedListener> zzTW;

        MatchUpdateReceivedBinderCallback(zze<OnTurnBasedMatchUpdateReceivedListener> listener) {
            this.zzTW = listener;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onTurnBasedMatchRemoved(String matchId) {
            this.zzTW.zza(new MatchRemovedNotifier(matchId));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzt(DataHolder dataHolder) {
            TurnBasedMatchBuffer turnBasedMatchBuffer = new TurnBasedMatchBuffer(dataHolder);
            try {
                TurnBasedMatch turnBasedMatchFreeze = turnBasedMatchBuffer.getCount() > 0 ? turnBasedMatchBuffer.get(0).freeze() : null;
                turnBasedMatchBuffer.release();
                if (turnBasedMatchFreeze != null) {
                    this.zzTW.zza(new MatchUpdateReceivedNotifier(turnBasedMatchFreeze));
                }
            } catch (Throwable th) {
                turnBasedMatchBuffer.release();
                throw th;
            }
        }
    }

    private static final class MatchUpdateReceivedNotifier implements zze.zzb<OnTurnBasedMatchUpdateReceivedListener> {
        private final TurnBasedMatch zzaeG;

        MatchUpdateReceivedNotifier(TurnBasedMatch match) {
            this.zzaeG = match;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnTurnBasedMatchUpdateReceivedListener onTurnBasedMatchUpdateReceivedListener) {
            onTurnBasedMatchUpdateReceivedListener.onTurnBasedMatchReceived(this.zzaeG);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class MessageReceivedNotifier implements zze.zzb<RealTimeMessageReceivedListener> {
        private final RealTimeMessage zzaeH;

        MessageReceivedNotifier(RealTimeMessage message) {
            this.zzaeH = message;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(RealTimeMessageReceivedListener realTimeMessageReceivedListener) {
            realTimeMessageReceivedListener.onRealTimeMessageReceived(this.zzaeH);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class NearbyPlayerDetectedNotifier implements zze.zzb<OnNearbyPlayerDetectedListener> {
        private final Player zzaeI;

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnNearbyPlayerDetectedListener onNearbyPlayerDetectedListener) {
            onNearbyPlayerDetectedListener.zza(this.zzaeI);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class NotifyAclLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Acls.LoadAclResult> zzHa;

        NotifyAclLoadedBinderCallback(zza.zzb<Acls.LoadAclResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzC(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadAclResultImpl(dataHolder));
        }
    }

    private static final class NotifyAclUpdatedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Status> zzHa;

        NotifyAclUpdatedBinderCallback(zza.zzb<Status> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzex(int i) {
            this.zzHa.zzd(GamesStatusCodes.zzep(i));
        }
    }

    private static final class OpenSnapshotResultImpl extends GamesDataHolderResult implements Snapshots.OpenSnapshotResult {
        private final Snapshot zzaeJ;
        private final String zzaeK;
        private final Snapshot zzaeL;
        private final Contents zzaeM;
        private final SnapshotContents zzaeN;

        OpenSnapshotResultImpl(DataHolder dataHolder, Contents currentContents) {
            this(dataHolder, null, currentContents, null, null);
        }

        OpenSnapshotResultImpl(DataHolder metadataHolder, String conflictId, Contents currentContents, Contents conflictContents, Contents resolutionContents) {
            super(metadataHolder);
            SnapshotMetadataBuffer snapshotMetadataBuffer = new SnapshotMetadataBuffer(metadataHolder);
            try {
                if (snapshotMetadataBuffer.getCount() == 0) {
                    this.zzaeJ = null;
                    this.zzaeL = null;
                } else if (snapshotMetadataBuffer.getCount() == 1) {
                    com.google.android.gms.common.internal.zzb.zzN(metadataHolder.getStatusCode() != 4004);
                    this.zzaeJ = new SnapshotEntity(new SnapshotMetadataEntity(snapshotMetadataBuffer.get(0)), new SnapshotContentsEntity(currentContents));
                    this.zzaeL = null;
                } else {
                    this.zzaeJ = new SnapshotEntity(new SnapshotMetadataEntity(snapshotMetadataBuffer.get(0)), new SnapshotContentsEntity(currentContents));
                    this.zzaeL = new SnapshotEntity(new SnapshotMetadataEntity(snapshotMetadataBuffer.get(1)), new SnapshotContentsEntity(conflictContents));
                }
                snapshotMetadataBuffer.release();
                this.zzaeK = conflictId;
                this.zzaeM = resolutionContents;
                this.zzaeN = new SnapshotContentsEntity(resolutionContents);
            } catch (Throwable th) {
                snapshotMetadataBuffer.release();
                throw th;
            }
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.OpenSnapshotResult
        public String getConflictId() {
            return this.zzaeK;
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.OpenSnapshotResult
        public Snapshot getConflictingSnapshot() {
            return this.zzaeL;
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.OpenSnapshotResult
        public SnapshotContents getResolutionSnapshotContents() {
            return this.zzaeN;
        }

        @Override // com.google.android.gms.games.snapshot.Snapshots.OpenSnapshotResult
        public Snapshot getSnapshot() {
            return this.zzaeJ;
        }
    }

    private static final class OwnerCoverPhotoUrisLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Players.LoadOwnerCoverPhotoUrisResult> zzHa;

        OwnerCoverPhotoUrisLoadedBinderCallback(zza.zzb<Players.LoadOwnerCoverPhotoUrisResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzf(int i, Bundle bundle) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzHa.zzd(new LoadOwnerCoverPhotoUrisResultImpl(i, bundle));
        }
    }

    private static final class P2PConnectedNotifier implements zze.zzb<RoomStatusUpdateListener> {
        private final String zzaeO;

        P2PConnectedNotifier(String participantId) {
            this.zzaeO = participantId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(RoomStatusUpdateListener roomStatusUpdateListener) {
            roomStatusUpdateListener.onP2PConnected(this.zzaeO);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class P2PDisconnectedNotifier implements zze.zzb<RoomStatusUpdateListener> {
        private final String zzaeO;

        P2PDisconnectedNotifier(String participantId) {
            this.zzaeO = participantId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(RoomStatusUpdateListener roomStatusUpdateListener) {
            roomStatusUpdateListener.onP2PDisconnected(this.zzaeO);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class PeerConnectedNotifier extends AbstractPeerStatusNotifier {
        PeerConnectedNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeersConnected(room, arrayList);
        }
    }

    private static final class PeerDeclinedNotifier extends AbstractPeerStatusNotifier {
        PeerDeclinedNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeerDeclined(room, arrayList);
        }
    }

    private static final class PeerDisconnectedNotifier extends AbstractPeerStatusNotifier {
        PeerDisconnectedNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeersDisconnected(room, arrayList);
        }
    }

    private static final class PeerInvitedToRoomNotifier extends AbstractPeerStatusNotifier {
        PeerInvitedToRoomNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeerInvitedToRoom(room, arrayList);
        }
    }

    private static final class PeerJoinedRoomNotifier extends AbstractPeerStatusNotifier {
        PeerJoinedRoomNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeerJoined(room, arrayList);
        }
    }

    private static final class PeerLeftRoomNotifier extends AbstractPeerStatusNotifier {
        PeerLeftRoomNotifier(DataHolder dataHolder, String[] participantIds) {
            super(dataHolder, participantIds);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractPeerStatusNotifier
        protected void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room, ArrayList<String> arrayList) {
            roomStatusUpdateListener.onPeerLeft(room, arrayList);
        }
    }

    private static final class PlayerLeaderboardScoreLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Leaderboards.LoadPlayerScoreResult> zzHa;

        PlayerLeaderboardScoreLoadedBinderCallback(zza.zzb<Leaderboards.LoadPlayerScoreResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzE(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadPlayerScoreResultImpl(dataHolder));
        }
    }

    private static final class PlayerXpForGameCategoriesLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Players.LoadXpForGameCategoriesResult> zzHa;

        PlayerXpForGameCategoriesLoadedBinderCallback(zza.zzb<Players.LoadXpForGameCategoriesResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzg(int i, Bundle bundle) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzHa.zzd(new LoadXpForGameCategoriesResultImpl(GamesStatusCodes.zzep(i), bundle));
        }
    }

    static final class PlayerXpStreamLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Players.LoadXpStreamResult> zzHa;

        PlayerXpStreamLoadedBinderCallback(zza.zzb<Players.LoadXpStreamResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzP(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadXpStreamResultImpl(dataHolder));
        }
    }

    private static final class PlayersLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Players.LoadPlayersResult> zzHa;

        PlayersLoadedBinderCallback(zza.zzb<Players.LoadPlayersResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzg(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadPlayersResultImpl(dataHolder));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzh(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadPlayersResultImpl(dataHolder));
        }
    }

    private static final class PopupLocationInfoBinderCallbacks extends AbstractGamesClient {
        private final PopupManager zzadT;

        public PopupLocationInfoBinderCallbacks(PopupManager popupManager) {
            this.zzadT = popupManager;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesClient, com.google.android.gms.games.internal.IGamesClient
        public PopupLocationInfoParcelable zznk() {
            return new PopupLocationInfoParcelable(this.zzadT.zzof());
        }
    }

    static final class ProfileSettingsLoadedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Players.LoadProfileSettingsResult> zzHa;

        ProfileSettingsLoadedBinderCallback(zza.zzb<Players.LoadProfileSettingsResult> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzQ(DataHolder dataHolder) {
            this.zzHa.zzd(new LoadProfileSettingsResultImpl(dataHolder));
        }
    }

    private static final class ProfileSettingsUpdatedBinderCallback extends AbstractGamesCallbacks {
        private final zza.zzb<Status> zzHa;

        ProfileSettingsUpdatedBinderCallback(zza.zzb<Status> holder) {
            this.zzHa = (zza.zzb) zzx.zzb(holder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzez(int i) {
            this.zzHa.zzd(GamesStatusCodes.zzep(i));
        }
    }

    private static final class QuestAcceptedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Quests.AcceptQuestResult> zzaeP;

        public QuestAcceptedBinderCallbacks(zza.zzb<Quests.AcceptQuestResult> resultHolder) {
            this.zzaeP = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzL(DataHolder dataHolder) {
            this.zzaeP.zzd(new AcceptQuestResultImpl(dataHolder));
        }
    }

    private static final class QuestCompletedNotifier implements zze.zzb<QuestUpdateListener> {
        private final Quest zzaea;

        QuestCompletedNotifier(Quest quest) {
            this.zzaea = quest;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(QuestUpdateListener questUpdateListener) {
            questUpdateListener.onQuestCompleted(this.zzaea);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class QuestMilestoneClaimBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Quests.ClaimMilestoneResult> zzaeQ;
        private final String zzaeR;

        public QuestMilestoneClaimBinderCallbacks(zza.zzb<Quests.ClaimMilestoneResult> resultHolder, String milestoneId) {
            this.zzaeQ = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
            this.zzaeR = (String) zzx.zzb(milestoneId, (Object) "MilestoneId must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzK(DataHolder dataHolder) {
            this.zzaeQ.zzd(new ClaimMilestoneResultImpl(dataHolder, this.zzaeR));
        }
    }

    private static final class QuestUpdateBinderCallback extends AbstractGamesCallbacks {
        private final zze<QuestUpdateListener> zzTW;

        QuestUpdateBinderCallback(zze<QuestUpdateListener> listener) {
            this.zzTW = listener;
        }

        private Quest zzT(DataHolder dataHolder) {
            QuestBuffer questBuffer = new QuestBuffer(dataHolder);
            try {
                return questBuffer.getCount() > 0 ? questBuffer.get(0).freeze() : null;
            } finally {
                questBuffer.release();
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzM(DataHolder dataHolder) {
            Quest questZzT = zzT(dataHolder);
            if (questZzT != null) {
                this.zzTW.zza(new QuestCompletedNotifier(questZzT));
            }
        }
    }

    private static final class QuestsLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Quests.LoadQuestsResult> zzaeS;

        public QuestsLoadedBinderCallbacks(zza.zzb<Quests.LoadQuestsResult> resultHolder) {
            this.zzaeS = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzO(DataHolder dataHolder) {
            this.zzaeS.zzd(new LoadQuestsResultImpl(dataHolder));
        }
    }

    private static final class RealTimeMessageSentNotifier implements zze.zzb<RealTimeMultiplayer.ReliableMessageSentCallback> {
        private final int zzLs;
        private final String zzaeT;
        private final int zzaeU;

        RealTimeMessageSentNotifier(int statusCode, int token, String recipientParticipantId) {
            this.zzLs = statusCode;
            this.zzaeU = token;
            this.zzaeT = recipientParticipantId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(RealTimeMultiplayer.ReliableMessageSentCallback reliableMessageSentCallback) {
            if (reliableMessageSentCallback != null) {
                reliableMessageSentCallback.onRealTimeMessageSent(this.zzLs, this.zzaeU, this.zzaeT);
            }
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class RealTimeReliableMessageBinderCallbacks extends AbstractGamesCallbacks {
        final zze<RealTimeMultiplayer.ReliableMessageSentCallback> zzaeV;

        public RealTimeReliableMessageBinderCallbacks(zze<RealTimeMultiplayer.ReliableMessageSentCallback> messageSentCallbacks) {
            this.zzaeV = messageSentCallbacks;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzb(int i, int i2, String str) {
            if (this.zzaeV != null) {
                this.zzaeV.zza(new RealTimeMessageSentNotifier(i, i2, str));
            }
        }
    }

    private static final class RequestReceivedBinderCallback extends AbstractGamesCallbacks {
        private final zze<OnRequestReceivedListener> zzTW;

        RequestReceivedBinderCallback(zze<OnRequestReceivedListener> listener) {
            this.zzTW = listener;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onRequestRemoved(String requestId) {
            this.zzTW.zza(new RequestRemovedNotifier(requestId));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzo(DataHolder dataHolder) {
            GameRequestBuffer gameRequestBuffer = new GameRequestBuffer(dataHolder);
            try {
                GameRequest gameRequestFreeze = gameRequestBuffer.getCount() > 0 ? gameRequestBuffer.get(0).freeze() : null;
                gameRequestBuffer.release();
                if (gameRequestFreeze != null) {
                    this.zzTW.zza(new RequestReceivedNotifier(gameRequestFreeze));
                }
            } catch (Throwable th) {
                gameRequestBuffer.release();
                throw th;
            }
        }
    }

    private static final class RequestReceivedNotifier implements zze.zzb<OnRequestReceivedListener> {
        private final GameRequest zzaeW;

        RequestReceivedNotifier(GameRequest request) {
            this.zzaeW = request;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnRequestReceivedListener onRequestReceivedListener) {
            onRequestReceivedListener.onRequestReceived(this.zzaeW);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class RequestRemovedNotifier implements zze.zzb<OnRequestReceivedListener> {
        private final String zzxv;

        RequestRemovedNotifier(String requestId) {
            this.zzxv = requestId;
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void zze(OnRequestReceivedListener onRequestReceivedListener) {
            onRequestReceivedListener.onRequestRemoved(this.zzxv);
        }

        @Override // com.google.android.gms.common.api.zze.zzb
        public void zzhX() {
        }
    }

    private static final class RequestSentBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Requests.SendRequestResult> zzaeX;

        public RequestSentBinderCallbacks(zza.zzb<Requests.SendRequestResult> resultHolder) {
            this.zzaeX = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzG(DataHolder dataHolder) {
            this.zzaeX.zzd(new SendRequestResultImpl(dataHolder));
        }
    }

    private static final class RequestSummariesLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Requests.LoadRequestSummariesResult> zzaeY;

        public RequestSummariesLoadedBinderCallbacks(zza.zzb<Requests.LoadRequestSummariesResult> resultHolder) {
            this.zzaeY = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzH(DataHolder dataHolder) {
            this.zzaeY.zzd(new LoadRequestSummariesResultImpl(dataHolder));
        }
    }

    private static final class RequestsLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Requests.LoadRequestsResult> zzaeZ;

        public RequestsLoadedBinderCallbacks(zza.zzb<Requests.LoadRequestsResult> resultHolder) {
            this.zzaeZ = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zze(int i, Bundle bundle) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzaeZ.zzd(new LoadRequestsResultImpl(GamesStatusCodes.zzep(i), bundle));
        }
    }

    private static final class RequestsUpdatedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Requests.UpdateRequestsResult> zzafa;

        public RequestsUpdatedBinderCallbacks(zza.zzb<Requests.UpdateRequestsResult> resultHolder) {
            this.zzafa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzF(DataHolder dataHolder) {
            this.zzafa.zzd(new UpdateRequestsResultImpl(dataHolder));
        }
    }

    private static final class RoomAutoMatchingNotifier extends AbstractRoomStatusNotifier {
        RoomAutoMatchingNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomStatusNotifier
        public void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room) {
            roomStatusUpdateListener.onRoomAutoMatching(room);
        }
    }

    private static final class RoomBinderCallbacks extends AbstractGamesCallbacks {
        private final zze<? extends RoomUpdateListener> zzafb;
        private final zze<? extends RoomStatusUpdateListener> zzafc;
        private final zze<RealTimeMessageReceivedListener> zzafd;

        public RoomBinderCallbacks(zze<RoomUpdateListener> roomCallbacks) {
            this.zzafb = (zze) zzx.zzb(roomCallbacks, "Callbacks must not be null");
            this.zzafc = null;
            this.zzafd = null;
        }

        public RoomBinderCallbacks(zze<? extends RoomUpdateListener> roomCallbacks, zze<? extends RoomStatusUpdateListener> roomStatusCallbacks, zze<RealTimeMessageReceivedListener> realTimeMessageReceivedCallbacks) {
            this.zzafb = (zze) zzx.zzb(roomCallbacks, "Callbacks must not be null");
            this.zzafc = roomStatusCallbacks;
            this.zzafd = realTimeMessageReceivedCallbacks;
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onLeftRoom(int statusCode, String externalRoomId) {
            this.zzafb.zza(new LeftRoomNotifier(statusCode, externalRoomId));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onP2PConnected(String participantId) {
            if (this.zzafc != null) {
                this.zzafc.zza(new P2PConnectedNotifier(participantId));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onP2PDisconnected(String participantId) {
            if (this.zzafc != null) {
                this.zzafc.zza(new P2PDisconnectedNotifier(participantId));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void onRealTimeMessageReceived(RealTimeMessage message) {
            if (this.zzafd != null) {
                this.zzafd.zza(new MessageReceivedNotifier(message));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzA(DataHolder dataHolder) {
            if (this.zzafc != null) {
                this.zzafc.zza(new DisconnectedFromRoomNotifier(dataHolder));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerInvitedToRoomNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzb(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerJoinedRoomNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzc(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerLeftRoomNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzd(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerDeclinedNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zze(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerConnectedNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzf(DataHolder dataHolder, String[] strArr) {
            if (this.zzafc != null) {
                this.zzafc.zza(new PeerDisconnectedNotifier(dataHolder, strArr));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzu(DataHolder dataHolder) {
            this.zzafb.zza(new RoomCreatedNotifier(dataHolder));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzv(DataHolder dataHolder) {
            this.zzafb.zza(new JoinedRoomNotifier(dataHolder));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzw(DataHolder dataHolder) {
            if (this.zzafc != null) {
                this.zzafc.zza(new RoomConnectingNotifier(dataHolder));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzx(DataHolder dataHolder) {
            if (this.zzafc != null) {
                this.zzafc.zza(new RoomAutoMatchingNotifier(dataHolder));
            }
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzy(DataHolder dataHolder) {
            this.zzafb.zza(new RoomConnectedNotifier(dataHolder));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzz(DataHolder dataHolder) {
            if (this.zzafc != null) {
                this.zzafc.zza(new ConnectedToRoomNotifier(dataHolder));
            }
        }
    }

    private static final class RoomConnectedNotifier extends AbstractRoomNotifier {
        RoomConnectedNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomNotifier
        public void zza(RoomUpdateListener roomUpdateListener, Room room, int i) {
            roomUpdateListener.onRoomConnected(i, room);
        }
    }

    private static final class RoomConnectingNotifier extends AbstractRoomStatusNotifier {
        RoomConnectingNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomStatusNotifier
        public void zza(RoomStatusUpdateListener roomStatusUpdateListener, Room room) {
            roomStatusUpdateListener.onRoomConnecting(room);
        }
    }

    private static final class RoomCreatedNotifier extends AbstractRoomNotifier {
        public RoomCreatedNotifier(DataHolder dataHolder) {
            super(dataHolder);
        }

        @Override // com.google.android.gms.games.internal.GamesClientImpl.AbstractRoomNotifier
        public void zza(RoomUpdateListener roomUpdateListener, Room room, int i) {
            roomUpdateListener.onRoomCreated(i, room);
        }
    }

    private static final class SendRequestResultImpl extends GamesDataHolderResult implements Requests.SendRequestResult {
        private final GameRequest zzaeW;

        SendRequestResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            GameRequestBuffer gameRequestBuffer = new GameRequestBuffer(dataHolder);
            try {
                if (gameRequestBuffer.getCount() > 0) {
                    this.zzaeW = gameRequestBuffer.get(0).freeze();
                } else {
                    this.zzaeW = null;
                }
            } finally {
                gameRequestBuffer.release();
            }
        }
    }

    private static final class SignOutCompleteBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Status> zzHa;

        public SignOutCompleteBinderCallbacks(zza.zzb<Status> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzhb() {
            this.zzHa.zzd(GamesStatusCodes.zzep(0));
        }
    }

    private static final class SnapshotCommittedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Snapshots.CommitSnapshotResult> zzafe;

        public SnapshotCommittedBinderCallbacks(zza.zzb<Snapshots.CommitSnapshotResult> resultHolder) {
            this.zzafe = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzJ(DataHolder dataHolder) {
            this.zzafe.zzd(new CommitSnapshotResultImpl(dataHolder));
        }
    }

    static final class SnapshotDeletedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Snapshots.DeleteSnapshotResult> zzHa;

        public SnapshotDeletedBinderCallbacks(zza.zzb<Snapshots.DeleteSnapshotResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzh(int i, String str) {
            this.zzHa.zzd(new DeleteSnapshotResultImpl(i, str));
        }
    }

    private static final class SnapshotOpenedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Snapshots.OpenSnapshotResult> zzaff;

        public SnapshotOpenedBinderCallbacks(zza.zzb<Snapshots.OpenSnapshotResult> resultHolder) {
            this.zzaff = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(DataHolder dataHolder, Contents contents) {
            this.zzaff.zzd(new OpenSnapshotResultImpl(dataHolder, contents));
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zza(DataHolder dataHolder, String str, Contents contents, Contents contents2, Contents contents3) {
            this.zzaff.zzd(new OpenSnapshotResultImpl(dataHolder, str, contents, contents2, contents3));
        }
    }

    private static final class SnapshotsLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Snapshots.LoadSnapshotsResult> zzafg;

        public SnapshotsLoadedBinderCallbacks(zza.zzb<Snapshots.LoadSnapshotsResult> resultHolder) {
            this.zzafg = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzI(DataHolder dataHolder) {
            this.zzafg.zzd(new LoadSnapshotsResultImpl(dataHolder));
        }
    }

    private static final class SubmitScoreBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<Leaderboards.SubmitScoreResult> zzHa;

        public SubmitScoreBinderCallbacks(zza.zzb<Leaderboards.SubmitScoreResult> resultHolder) {
            this.zzHa = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzf(DataHolder dataHolder) {
            this.zzHa.zzd(new SubmitScoreResultImpl(dataHolder));
        }
    }

    private static final class SubmitScoreResultImpl extends GamesDataHolderResult implements Leaderboards.SubmitScoreResult {
        private final ScoreSubmissionData zzafh;

        public SubmitScoreResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            try {
                this.zzafh = new ScoreSubmissionData(dataHolder);
            } finally {
                dataHolder.close();
            }
        }

        @Override // com.google.android.gms.games.leaderboard.Leaderboards.SubmitScoreResult
        public ScoreSubmissionData getScoreData() {
            return this.zzafh;
        }
    }

    private static final class TurnBasedMatchCanceledBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.CancelMatchResult> zzafi;

        public TurnBasedMatchCanceledBinderCallbacks(zza.zzb<TurnBasedMultiplayer.CancelMatchResult> resultHolder) {
            this.zzafi = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzg(int i, String str) {
            this.zzafi.zzd(new CancelMatchResultImpl(GamesStatusCodes.zzep(i), str));
        }
    }

    private static final class TurnBasedMatchInitiatedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzafj;

        public TurnBasedMatchInitiatedBinderCallbacks(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> resultHolder) {
            this.zzafj = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzq(DataHolder dataHolder) {
            this.zzafj.zzd(new InitiateMatchResultImpl(dataHolder));
        }
    }

    private static final class TurnBasedMatchLeftBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.LeaveMatchResult> zzafk;

        public TurnBasedMatchLeftBinderCallbacks(zza.zzb<TurnBasedMultiplayer.LeaveMatchResult> resultHolder) {
            this.zzafk = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzs(DataHolder dataHolder) {
            this.zzafk.zzd(new LeaveMatchResultImpl(dataHolder));
        }
    }

    private static final class TurnBasedMatchLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.LoadMatchResult> zzafl;

        public TurnBasedMatchLoadedBinderCallbacks(zza.zzb<TurnBasedMultiplayer.LoadMatchResult> resultHolder) {
            this.zzafl = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzp(DataHolder dataHolder) {
            this.zzafl.zzd(new LoadMatchResultImpl(dataHolder));
        }
    }

    private static abstract class TurnBasedMatchResult extends GamesDataHolderResult {
        final TurnBasedMatch zzaeG;

        TurnBasedMatchResult(DataHolder dataHolder) {
            super(dataHolder);
            TurnBasedMatchBuffer turnBasedMatchBuffer = new TurnBasedMatchBuffer(dataHolder);
            try {
                if (turnBasedMatchBuffer.getCount() > 0) {
                    this.zzaeG = turnBasedMatchBuffer.get(0).freeze();
                } else {
                    this.zzaeG = null;
                }
            } finally {
                turnBasedMatchBuffer.release();
            }
        }

        public TurnBasedMatch getMatch() {
            return this.zzaeG;
        }
    }

    private static final class TurnBasedMatchUpdatedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.UpdateMatchResult> zzafm;

        public TurnBasedMatchUpdatedBinderCallbacks(zza.zzb<TurnBasedMultiplayer.UpdateMatchResult> resultHolder) {
            this.zzafm = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzr(DataHolder dataHolder) {
            this.zzafm.zzd(new UpdateMatchResultImpl(dataHolder));
        }
    }

    private static final class TurnBasedMatchesLoadedBinderCallbacks extends AbstractGamesCallbacks {
        private final zza.zzb<TurnBasedMultiplayer.LoadMatchesResult> zzafn;

        public TurnBasedMatchesLoadedBinderCallbacks(zza.zzb<TurnBasedMultiplayer.LoadMatchesResult> resultHolder) {
            this.zzafn = (zza.zzb) zzx.zzb(resultHolder, "Holder must not be null");
        }

        @Override // com.google.android.gms.games.internal.AbstractGamesCallbacks, com.google.android.gms.games.internal.IGamesCallbacks
        public void zzd(int i, Bundle bundle) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzafn.zzd(new LoadMatchesResultImpl(GamesStatusCodes.zzep(i), bundle));
        }
    }

    private static final class UpdateAchievementResultImpl implements Achievements.UpdateAchievementResult {
        private final Status zzHb;
        private final String zzacY;

        UpdateAchievementResultImpl(int statusCode, String achievementId) {
            this.zzHb = GamesStatusCodes.zzep(statusCode);
            this.zzacY = achievementId;
        }

        @Override // com.google.android.gms.games.achievement.Achievements.UpdateAchievementResult
        public String getAchievementId() {
            return this.zzacY;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private static final class UpdateMatchResultImpl extends TurnBasedMatchResult implements TurnBasedMultiplayer.UpdateMatchResult {
        UpdateMatchResultImpl(DataHolder dataHolder) {
            super(dataHolder);
        }
    }

    private static final class UpdateRequestsResultImpl extends GamesDataHolderResult implements Requests.UpdateRequestsResult {
        private final RequestUpdateOutcomes zzafo;

        UpdateRequestsResultImpl(DataHolder dataHolder) {
            super(dataHolder);
            this.zzafo = RequestUpdateOutcomes.zzW(dataHolder);
        }

        @Override // com.google.android.gms.games.request.Requests.UpdateRequestsResult
        public Set<String> getRequestIds() {
            return this.zzafo.getRequestIds();
        }

        @Override // com.google.android.gms.games.request.Requests.UpdateRequestsResult
        public int getRequestOutcome(String requestId) {
            return this.zzafo.getRequestOutcome(requestId);
        }
    }

    public GamesClientImpl(Context context, Looper looper, zzf clientSettings, Games.GamesOptions options, GoogleApiClient.ConnectionCallbacks connectedListener, GoogleApiClient.OnConnectionFailedListener connectionFailedListener) {
        super(context, looper, 1, connectedListener, connectionFailedListener, clientSettings);
        this.zzadP = new EventIncrementManager() { // from class: com.google.android.gms.games.internal.GamesClientImpl.1
            @Override // com.google.android.gms.games.internal.events.EventIncrementManager
            public EventIncrementCache zznM() {
                return GamesClientImpl.this.new GameClientEventIncrementCache();
            }
        };
        this.zzadU = false;
        this.zzadQ = clientSettings.zziR();
        this.zzadV = new Binder();
        this.zzadT = PopupManager.zza(this, clientSettings.zziO());
        zzl(clientSettings.zziT());
        this.zzadW = hashCode();
        this.zzadX = options;
        registerConnectionCallbacks(this);
        registerConnectionFailedListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Room zzR(DataHolder dataHolder) {
        RoomBuffer roomBuffer = new RoomBuffer(dataHolder);
        try {
            return roomBuffer.getCount() > 0 ? roomBuffer.get(0).freeze() : null;
        } finally {
            roomBuffer.release();
        }
    }

    private void zznn() {
        this.zzadR = null;
        this.zzadS = null;
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.api.Api.zza
    public void connect() {
        zznn();
        super.connect();
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.api.Api.zza
    public void disconnect() {
        this.zzadU = false;
        if (isConnected()) {
            try {
                IGamesService iGamesServiceZzjb = zzjb();
                iGamesServiceZzjb.zznL();
                this.zzadP.flush();
                iGamesServiceZzjb.zzu(this.zzadW);
            } catch (RemoteException e) {
                GamesLog.zzr("GamesClientImpl", "Failed to notify client disconnect.");
            }
        }
        super.disconnect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle connectionHint) {
        if (this.zzadU) {
            this.zzadT.zzoc();
            this.zzadU = false;
        }
        if (this.zzadX.zzacA) {
            return;
        }
        zzno();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult result) {
        this.zzadU = false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int cause) {
    }

    public int zza(zze<RealTimeMultiplayer.ReliableMessageSentCallback> zzeVar, byte[] bArr, String str, String str2) {
        try {
            return zzjb().zza(new RealTimeReliableMessageBinderCallbacks(zzeVar), bArr, str, str2);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public int zza(byte[] bArr, String str, String[] strArr) {
        zzx.zzb(strArr, "Participant IDs must not be null");
        try {
            return zzjb().zzb(bArr, str, strArr);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public Intent zza(int i, int i2, boolean z) {
        try {
            return zzjb().zza(i, i2, z);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zza(int i, byte[] bArr, int i2, Bitmap bitmap, String str) {
        try {
            Intent intentZza = zzjb().zza(i, bArr, i2, str);
            zzx.zzb(bitmap, "Must provide a non null icon");
            intentZza.putExtra("com.google.android.gms.games.REQUEST_ITEM_ICON", bitmap);
            return intentZza;
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zza(PlayerEntity playerEntity) {
        try {
            return zzjb().zza(playerEntity);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zza(Room room, int i) {
        try {
            return zzjb().zza((RoomEntity) room.freeze(), i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zza(String str, boolean z, boolean z2, int i) {
        try {
            return zzjb().zza(str, z, z2, i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected void zza(int i, IBinder iBinder, Bundle bundle) {
        if (i == 0 && bundle != null) {
            bundle.setClassLoader(GamesClientImpl.class.getClassLoader());
            this.zzadU = bundle.getBoolean("show_welcome_popup");
            this.zzadR = (PlayerEntity) bundle.getParcelable("com.google.android.gms.games.current_player");
            this.zzadS = (GameEntity) bundle.getParcelable("com.google.android.gms.games.current_game");
        }
        super.zza(i, iBinder, bundle);
    }

    public void zza(IBinder iBinder, Bundle bundle) {
        if (isConnected()) {
            try {
                zzjb().zza(iBinder, bundle);
            } catch (RemoteException e) {
                GamesLog.zzr("GamesClientImpl", "service died");
            }
        }
    }

    public void zza(zza.zzb<Requests.LoadRequestsResult> zzbVar, int i, int i2, int i3) throws RemoteException {
        zzjb().zza(new RequestsLoadedBinderCallbacks(zzbVar), i, i2, i3);
    }

    public void zza(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, int i, int i2, boolean z, boolean z2) throws RemoteException {
        zzjb().zza(new ExtendedGamesLoadedBinderCallback(zzbVar), i, i2, z, z2);
    }

    public void zza(zza.zzb<AppContents.LoadAppContentResult> zzbVar, int i, String str, String[] strArr, boolean z) throws RemoteException {
        zzjb().zza(new AppContentLoadedBinderCallbacks(zzbVar), i, str, strArr, z);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zza(new PlayersLoadedBinderCallback(zzbVar), i, z, z2);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.LoadMatchesResult> zzbVar, int i, int[] iArr) throws RemoteException {
        zzjb().zza(new TurnBasedMatchesLoadedBinderCallbacks(zzbVar), i, iArr);
    }

    public void zza(zza.zzb<Leaderboards.LoadScoresResult> zzbVar, LeaderboardScoreBuffer leaderboardScoreBuffer, int i, int i2) throws RemoteException {
        zzjb().zza(new LeaderboardScoresLoadedBinderCallback(zzbVar), leaderboardScoreBuffer.zzoQ().zzoR(), i, i2);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzbVar, TurnBasedMatchConfig turnBasedMatchConfig) throws RemoteException {
        zzjb().zza(new TurnBasedMatchInitiatedBinderCallbacks(zzbVar), turnBasedMatchConfig.getVariant(), turnBasedMatchConfig.zzoX(), turnBasedMatchConfig.getInvitedPlayerIds(), turnBasedMatchConfig.getAutoMatchCriteria());
    }

    public void zza(zza.zzb<Snapshots.CommitSnapshotResult> zzbVar, Snapshot snapshot, SnapshotMetadataChange snapshotMetadataChange) throws RemoteException {
        SnapshotContents snapshotContents = snapshot.getSnapshotContents();
        zzx.zza(!snapshotContents.isClosed(), "Snapshot already closed");
        com.google.android.gms.common.data.zza zzaVarZzpc = snapshotMetadataChange.zzpc();
        if (zzaVarZzpc != null) {
            zzaVarZzpc.zza(getContext().getCacheDir());
        }
        Contents contentsZzkq = snapshotContents.zzkq();
        snapshotContents.close();
        zzjb().zza(new SnapshotCommittedBinderCallbacks(zzbVar), snapshot.getMetadata().getSnapshotId(), (SnapshotMetadataChangeEntity) snapshotMetadataChange, contentsZzkq);
    }

    public void zza(zza.zzb<Achievements.UpdateAchievementResult> zzbVar, String str) throws RemoteException {
        zzjb().zza(zzbVar == null ? null : new AchievementUpdatedBinderCallback(zzbVar), str, this.zzadT.zzoe(), this.zzadT.zzod());
    }

    public void zza(zza.zzb<Achievements.UpdateAchievementResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zza(zzbVar == null ? null : new AchievementUpdatedBinderCallback(zzbVar), str, i, this.zzadT.zzoe(), this.zzadT.zzod());
    }

    public void zza(zza.zzb<Leaderboards.LoadScoresResult> zzbVar, String str, int i, int i2, int i3, boolean z) throws RemoteException {
        zzjb().zza(new LeaderboardScoresLoadedBinderCallback(zzbVar), str, i, i2, i3, z);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        switch (str) {
            case "played_with":
                zzjb().zzd(new PlayersLoadedBinderCallback(zzbVar), str, i, z, z2);
                return;
            default:
                throw new IllegalArgumentException("Invalid player collection: " + str);
        }
    }

    public void zza(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str, int i, boolean z, boolean z2, boolean z3, boolean z4) throws RemoteException {
        zzjb().zza(new ExtendedGamesLoadedBinderCallback(zzbVar), str, i, z, z2, z3, z4);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.LoadMatchesResult> zzbVar, String str, int i, int[] iArr) throws RemoteException {
        zzjb().zza(new TurnBasedMatchesLoadedBinderCallbacks(zzbVar), str, i, iArr);
    }

    public void zza(zza.zzb<Leaderboards.SubmitScoreResult> zzbVar, String str, long j, String str2) throws RemoteException {
        zzjb().zza(zzbVar == null ? null : new SubmitScoreBinderCallbacks(zzbVar), str, j, str2);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.LeaveMatchResult> zzbVar, String str, String str2) throws RemoteException {
        zzjb().zzc(new TurnBasedMatchLeftBinderCallbacks(zzbVar), str, str2);
    }

    public void zza(zza.zzb<Leaderboards.LoadPlayerScoreResult> zzbVar, String str, String str2, int i, int i2) throws RemoteException {
        zzjb().zza(new PlayerLeaderboardScoreLoadedBinderCallback(zzbVar), str, str2, i, i2);
    }

    public void zza(zza.zzb<Requests.LoadRequestsResult> zzbVar, String str, String str2, int i, int i2, int i3) throws RemoteException {
        zzjb().zza(new RequestsLoadedBinderCallbacks(zzbVar), str, str2, i, i2, i3);
    }

    public void zza(zza.zzb<Leaderboards.LoadScoresResult> zzbVar, String str, String str2, int i, int i2, int i3, boolean z) throws RemoteException {
        zzjb().zza(new LeaderboardScoresLoadedBinderCallback(zzbVar), str, str2, i, i2, i3, z);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, String str, String str2, int i, boolean z, boolean z2) throws RemoteException {
        switch (str) {
            case "circled":
            case "played_with":
            case "nearby":
                zzjb().zza(new PlayersLoadedBinderCallback(zzbVar), str, str2, i, z, z2);
                return;
            default:
                throw new IllegalArgumentException("Invalid player collection: " + str);
        }
    }

    public void zza(zza.zzb<Snapshots.OpenSnapshotResult> zzbVar, String str, String str2, SnapshotMetadataChange snapshotMetadataChange, SnapshotContents snapshotContents) throws RemoteException {
        zzx.zza(!snapshotContents.isClosed(), "SnapshotContents already closed");
        com.google.android.gms.common.data.zza zzaVarZzpc = snapshotMetadataChange.zzpc();
        if (zzaVarZzpc != null) {
            zzaVarZzpc.zza(getContext().getCacheDir());
        }
        Contents contentsZzkq = snapshotContents.zzkq();
        snapshotContents.close();
        zzjb().zza(new SnapshotOpenedBinderCallbacks(zzbVar), str, str2, (SnapshotMetadataChangeEntity) snapshotMetadataChange, contentsZzkq);
    }

    public void zza(zza.zzb<Leaderboards.LeaderboardMetadataResult> zzbVar, String str, String str2, boolean z) throws RemoteException {
        zzjb().zzb(new LeaderboardsLoadedBinderCallback(zzbVar), str, str2, z);
    }

    public void zza(zza.zzb<Quests.LoadQuestsResult> zzbVar, String str, String str2, boolean z, String[] strArr) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new QuestsLoadedBinderCallbacks(zzbVar), str, str2, strArr, z);
    }

    public void zza(zza.zzb<Quests.LoadQuestsResult> zzbVar, String str, String str2, int[] iArr, int i, boolean z) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new QuestsLoadedBinderCallbacks(zzbVar), str, str2, iArr, i, z);
    }

    public void zza(zza.zzb<Requests.UpdateRequestsResult> zzbVar, String str, String str2, String[] strArr) throws RemoteException {
        zzjb().zza(new RequestsUpdatedBinderCallbacks(zzbVar), str, str2, strArr);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, String str, boolean z) throws RemoteException {
        zzjb().zzf(new PlayersLoadedBinderCallback(zzbVar), str, z);
    }

    public void zza(zza.zzb<Snapshots.OpenSnapshotResult> zzbVar, String str, boolean z, int i) throws RemoteException {
        zzjb().zza(new SnapshotOpenedBinderCallbacks(zzbVar), str, z, i);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.UpdateMatchResult> zzbVar, String str, byte[] bArr, String str2, ParticipantResult[] participantResultArr) throws RemoteException {
        zzjb().zza(new TurnBasedMatchUpdatedBinderCallbacks(zzbVar), str, bArr, str2, participantResultArr);
    }

    public void zza(zza.zzb<TurnBasedMultiplayer.UpdateMatchResult> zzbVar, String str, byte[] bArr, ParticipantResult[] participantResultArr) throws RemoteException {
        zzjb().zza(new TurnBasedMatchUpdatedBinderCallbacks(zzbVar), str, bArr, participantResultArr);
    }

    public void zza(zza.zzb<Requests.SendRequestResult> zzbVar, String str, String[] strArr, int i, byte[] bArr, int i2) throws RemoteException {
        zzjb().zza(new RequestSentBinderCallbacks(zzbVar), str, strArr, i, bArr, i2);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zzc(new PlayersLoadedBinderCallback(zzbVar), z);
    }

    public void zza(zza.zzb<Status> zzbVar, boolean z, Bundle bundle) throws RemoteException {
        zzjb().zza(new ContactSettingsUpdatedBinderCallback(zzbVar), z, bundle);
    }

    public void zza(zza.zzb<Events.LoadEventsResult> zzbVar, boolean z, String... strArr) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new EventsLoadedBinderCallback(zzbVar), z, strArr);
    }

    public void zza(zza.zzb<Quests.LoadQuestsResult> zzbVar, int[] iArr, int i, boolean z) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new QuestsLoadedBinderCallbacks(zzbVar), iArr, i, z);
    }

    public void zza(zza.zzb<Players.LoadPlayersResult> zzbVar, String[] strArr) throws RemoteException {
        zzjb().zzc(new PlayersLoadedBinderCallback(zzbVar), strArr);
    }

    public void zza(zze<OnInvitationReceivedListener> zzeVar) {
        try {
            zzjb().zza(new InvitationReceivedBinderCallback(zzeVar), this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zza(zze<RoomUpdateListener> zzeVar, zze<RoomStatusUpdateListener> zzeVar2, zze<RealTimeMessageReceivedListener> zzeVar3, RoomConfig roomConfig) {
        try {
            zzjb().zza((IGamesCallbacks) new RoomBinderCallbacks(zzeVar, zzeVar2, zzeVar3), (IBinder) this.zzadV, roomConfig.getVariant(), roomConfig.getInvitedPlayerIds(), roomConfig.getAutoMatchCriteria(), false, this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zza(zze<RoomUpdateListener> zzeVar, String str) {
        try {
            zzjb().zzc(new RoomBinderCallbacks(zzeVar), str);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zza(Snapshot snapshot) {
        SnapshotContents snapshotContents = snapshot.getSnapshotContents();
        zzx.zza(!snapshotContents.isClosed(), "Snapshot already closed");
        Contents contentsZzkq = snapshotContents.zzkq();
        snapshotContents.close();
        try {
            zzjb().zza(contentsZzkq);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzk
    /* JADX INFO: renamed from: zzaW, reason: merged with bridge method [inline-methods] */
    public IGamesService zzp(IBinder iBinder) {
        return IGamesService.Stub.zzaZ(iBinder);
    }

    public Intent zzb(int i, int i2, boolean z) {
        try {
            return zzjb().zzb(i, i2, z);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zzb(int[] iArr) {
        try {
            return zzjb().zzb(iArr);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public void zzb(zza.zzb<Status> zzbVar) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new SignOutCompleteBinderCallbacks(zzbVar));
    }

    public void zzb(zza.zzb<Players.LoadPlayersResult> zzbVar, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzb(new PlayersLoadedBinderCallback(zzbVar), i, z, z2);
    }

    public void zzb(zza.zzb<Achievements.UpdateAchievementResult> zzbVar, String str) throws RemoteException {
        zzjb().zzb(zzbVar == null ? null : new AchievementUpdatedBinderCallback(zzbVar), str, this.zzadT.zzoe(), this.zzadT.zzod());
    }

    public void zzb(zza.zzb<Achievements.UpdateAchievementResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zzb(zzbVar == null ? null : new AchievementUpdatedBinderCallback(zzbVar), str, i, this.zzadT.zzoe(), this.zzadT.zzod());
    }

    public void zzb(zza.zzb<Leaderboards.LoadScoresResult> zzbVar, String str, int i, int i2, int i3, boolean z) throws RemoteException {
        zzjb().zzb(new LeaderboardScoresLoadedBinderCallback(zzbVar), str, i, i2, i3, z);
    }

    public void zzb(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zza(new ExtendedGamesLoadedBinderCallback(zzbVar), str, i, z, z2);
    }

    public void zzb(zza.zzb<Quests.ClaimMilestoneResult> zzbVar, String str, String str2) throws RemoteException {
        this.zzadP.flush();
        zzjb().zzf(new QuestMilestoneClaimBinderCallbacks(zzbVar, str2), str, str2);
    }

    public void zzb(zza.zzb<Leaderboards.LoadScoresResult> zzbVar, String str, String str2, int i, int i2, int i3, boolean z) throws RemoteException {
        zzjb().zzb(new LeaderboardScoresLoadedBinderCallback(zzbVar), str, str2, i, i2, i3, z);
    }

    public void zzb(zza.zzb<Players.LoadPlayersResult> zzbVar, String str, String str2, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzb(new PlayersLoadedBinderCallback(zzbVar), str, str2, i, z, z2);
    }

    public void zzb(zza.zzb<Achievements.LoadAchievementsResult> zzbVar, String str, String str2, boolean z) throws RemoteException {
        zzjb().zza(new AchievementsLoadedBinderCallback(zzbVar), str, str2, z);
    }

    public void zzb(zza.zzb<Leaderboards.LeaderboardMetadataResult> zzbVar, String str, boolean z) throws RemoteException {
        zzjb().zzc(new LeaderboardsLoadedBinderCallback(zzbVar), str, z);
    }

    public void zzb(zza.zzb<Leaderboards.LeaderboardMetadataResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zzb(new LeaderboardsLoadedBinderCallback(zzbVar), z);
    }

    public void zzb(zza.zzb<Quests.LoadQuestsResult> zzbVar, boolean z, String[] strArr) throws RemoteException {
        this.zzadP.flush();
        zzjb().zza(new QuestsLoadedBinderCallbacks(zzbVar), strArr, z);
    }

    public void zzb(zza.zzb<Requests.UpdateRequestsResult> zzbVar, String[] strArr) throws RemoteException {
        zzjb().zza(new RequestsUpdatedBinderCallbacks(zzbVar), strArr);
    }

    public void zzb(zze<OnTurnBasedMatchUpdateReceivedListener> zzeVar) {
        try {
            zzjb().zzb(new MatchUpdateReceivedBinderCallback(zzeVar), this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zzb(zze<RoomUpdateListener> zzeVar, zze<RoomStatusUpdateListener> zzeVar2, zze<RealTimeMessageReceivedListener> zzeVar3, RoomConfig roomConfig) {
        try {
            zzjb().zza((IGamesCallbacks) new RoomBinderCallbacks(zzeVar, zzeVar2, zzeVar3), (IBinder) this.zzadV, roomConfig.getInvitationId(), false, this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zzbO(String str) {
        try {
            zzjb().zzbW(str);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public Intent zzbP(String str) {
        try {
            return zzjb().zzbP(str);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public void zzbQ(String str) {
        try {
            zzjb().zza(str, this.zzadT.zzoe(), this.zzadT.zzod());
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zzc(zza.zzb<Invitations.LoadInvitationsResult> zzbVar, int i) throws RemoteException {
        zzjb().zza((IGamesCallbacks) new InvitationsLoadedBinderCallback(zzbVar), i);
    }

    public void zzc(zza.zzb<Players.LoadPlayersResult> zzbVar, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzc(new PlayersLoadedBinderCallback(zzbVar), i, z, z2);
    }

    public void zzc(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzbVar, String str) throws RemoteException {
        zzjb().zzl(new TurnBasedMatchInitiatedBinderCallbacks(zzbVar), str);
    }

    public void zzc(zza.zzb<Players.LoadXpStreamResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zzb(new PlayerXpStreamLoadedBinderCallback(zzbVar), str, i);
    }

    public void zzc(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zze(new ExtendedGamesLoadedBinderCallback(zzbVar), str, i, z, z2);
    }

    public void zzc(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzbVar, String str, String str2) throws RemoteException {
        zzjb().zzd(new TurnBasedMatchInitiatedBinderCallbacks(zzbVar), str, str2);
    }

    public void zzc(zza.zzb<Snapshots.LoadSnapshotsResult> zzbVar, String str, String str2, boolean z) throws RemoteException {
        zzjb().zzc(new SnapshotsLoadedBinderCallbacks(zzbVar), str, str2, z);
    }

    public void zzc(zza.zzb<Leaderboards.LeaderboardMetadataResult> zzbVar, String str, boolean z) throws RemoteException {
        zzjb().zzd(new LeaderboardsLoadedBinderCallback(zzbVar), str, z);
    }

    public void zzc(zza.zzb<Achievements.LoadAchievementsResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zza(new AchievementsLoadedBinderCallback(zzbVar), z);
    }

    public void zzc(zza.zzb<Requests.UpdateRequestsResult> zzbVar, String[] strArr) throws RemoteException {
        zzjb().zzb(new RequestsUpdatedBinderCallbacks(zzbVar), strArr);
    }

    public void zzc(zze<QuestUpdateListener> zzeVar) {
        try {
            zzjb().zzd(new QuestUpdateBinderCallback(zzeVar), this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcF() {
        return "com.google.android.gms.games.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcG() {
        return "com.google.android.gms.games.internal.IGamesService";
    }

    public int zzd(byte[] bArr, String str) {
        try {
            return zzjb().zzb(bArr, str, (String[]) null);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public void zzd(zza.zzb<Players.LoadPlayersResult> zzbVar, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zze(new PlayersLoadedBinderCallback(zzbVar), i, z, z2);
    }

    public void zzd(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzbVar, String str) throws RemoteException {
        zzjb().zzm(new TurnBasedMatchInitiatedBinderCallbacks(zzbVar), str);
    }

    public void zzd(zza.zzb<Players.LoadXpStreamResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zzc(new PlayerXpStreamLoadedBinderCallback(zzbVar), str, i);
    }

    public void zzd(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzf(new ExtendedGamesLoadedBinderCallback(zzbVar), str, i, z, z2);
    }

    public void zzd(zza.zzb<TurnBasedMultiplayer.InitiateMatchResult> zzbVar, String str, String str2) throws RemoteException {
        zzjb().zze(new TurnBasedMatchInitiatedBinderCallbacks(zzbVar), str, str2);
    }

    public void zzd(zza.zzb<Notifications.GameMuteStatusChangeResult> zzbVar, String str, boolean z) throws RemoteException {
        zzjb().zza(new GameMuteStatusChangedBinderCallback(zzbVar), str, z);
    }

    public void zzd(zza.zzb<Events.LoadEventsResult> zzbVar, boolean z) throws RemoteException {
        this.zzadP.flush();
        zzjb().zzf(new EventsLoadedBinderCallback(zzbVar), z);
    }

    public void zzd(zze<OnRequestReceivedListener> zzeVar) {
        try {
            zzjb().zzc(new RequestReceivedBinderCallback(zzeVar), this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zze(zza.zzb<TurnBasedMultiplayer.LeaveMatchResult> zzbVar, String str) throws RemoteException {
        zzjb().zzo(new TurnBasedMatchLeftBinderCallbacks(zzbVar), str);
    }

    public void zze(zza.zzb<Invitations.LoadInvitationsResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zzb((IGamesCallbacks) new InvitationsLoadedBinderCallback(zzbVar), str, i, false);
    }

    public void zze(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzc(new ExtendedGamesLoadedBinderCallback(zzbVar), str, i, z, z2);
    }

    public void zze(zza.zzb<Snapshots.LoadSnapshotsResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zzd(new SnapshotsLoadedBinderCallbacks(zzbVar), z);
    }

    public void zzeB(int i) {
        this.zzadT.setGravity(i);
    }

    public void zzeC(int i) {
        try {
            zzjb().zzeC(i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected List<String> zzf(List<String> list) {
        boolean z;
        boolean z2;
        int size = list.size();
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (i < size) {
            String str = list.get(i);
            if (str.equals(Scopes.GAMES)) {
                z = z3;
                z2 = true;
            } else if (str.equals("https://www.googleapis.com/auth/games.firstparty")) {
                z = true;
                z2 = z4;
            } else {
                z = z3;
                z2 = z4;
            }
            i++;
            z4 = z2;
            z3 = z;
        }
        if (z3) {
            zzx.zza(!z4, "Cannot have both %s and %s!", Scopes.GAMES, "https://www.googleapis.com/auth/games.firstparty");
        } else {
            zzx.zza(z4, "Games APIs requires %s to function.", Scopes.GAMES);
        }
        return list;
    }

    public void zzf(zza.zzb<GamesMetadata.LoadGamesResult> zzbVar) throws RemoteException {
        zzjb().zzd(new GamesLoadedBinderCallback(zzbVar));
    }

    public void zzf(zza.zzb<TurnBasedMultiplayer.CancelMatchResult> zzbVar, String str) throws RemoteException {
        zzjb().zzn(new TurnBasedMatchCanceledBinderCallbacks(zzbVar), str);
    }

    public void zzf(zza.zzb<Requests.LoadRequestSummariesResult> zzbVar, String str, int i) throws RemoteException {
        zzjb().zza((IGamesCallbacks) new RequestSummariesLoadedBinderCallbacks(zzbVar), str, i);
    }

    public void zzf(zza.zzb<Players.LoadPlayersResult> zzbVar, String str, int i, boolean z, boolean z2) throws RemoteException {
        zzjb().zzb(new PlayersLoadedBinderCallback(zzbVar), str, i, z, z2);
    }

    public void zzf(zza.zzb<Players.LoadProfileSettingsResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zzg(new ProfileSettingsLoadedBinderCallback(zzbVar), z);
    }

    public void zzg(zza.zzb<Players.LoadOwnerCoverPhotoUrisResult> zzbVar) throws RemoteException {
        zzjb().zzj(new OwnerCoverPhotoUrisLoadedBinderCallback(zzbVar));
    }

    public void zzg(zza.zzb<TurnBasedMultiplayer.LoadMatchResult> zzbVar, String str) throws RemoteException {
        zzjb().zzp(new TurnBasedMatchLoadedBinderCallbacks(zzbVar), str);
    }

    public void zzg(zza.zzb<Status> zzbVar, boolean z) throws RemoteException {
        zzjb().zzh(new ProfileSettingsUpdatedBinderCallback(zzbVar), z);
    }

    public void zzh(zza.zzb<Acls.LoadAclResult> zzbVar) throws RemoteException {
        zzjb().zzh(new NotifyAclLoadedBinderCallback(zzbVar));
    }

    public void zzh(zza.zzb<Quests.AcceptQuestResult> zzbVar, String str) throws RemoteException {
        this.zzadP.flush();
        zzjb().zzu(new QuestAcceptedBinderCallbacks(zzbVar), str);
    }

    public void zzh(zza.zzb<Notifications.ContactSettingLoadResult> zzbVar, boolean z) throws RemoteException {
        zzjb().zze(new ContactSettingsLoadedBinderCallback(zzbVar), z);
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.api.Api.zza
    public boolean zzhc() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.internal.zzl.zza
    public Bundle zzhp() {
        try {
            Bundle bundleZzhp = zzjb().zzhp();
            if (bundleZzhp == null) {
                return bundleZzhp;
            }
            bundleZzhp.setClassLoader(GamesClientImpl.class.getClassLoader());
            return bundleZzhp;
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected Bundle zzhq() {
        String string = getContext().getResources().getConfiguration().locale.toString();
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.gms.games.key.gamePackageName", this.zzadQ);
        bundle.putBoolean("com.google.android.gms.games.key.isHeadless", this.zzadX.zzacA);
        bundle.putBoolean("com.google.android.gms.games.key.showConnectingPopup", this.zzadX.zzacB);
        bundle.putInt("com.google.android.gms.games.key.connectingPopupGravity", this.zzadX.zzacC);
        bundle.putBoolean("com.google.android.gms.games.key.retryingSignIn", this.zzadX.zzacD);
        bundle.putInt("com.google.android.gms.games.key.sdkVariant", this.zzadX.zzacE);
        bundle.putString("com.google.android.gms.games.key.forceResolveAccountKey", this.zzadX.zzacF);
        bundle.putStringArrayList("com.google.android.gms.games.key.proxyApis", this.zzadX.zzacG);
        bundle.putString("com.google.android.gms.games.key.desiredLocale", string);
        bundle.putParcelable("com.google.android.gms.games.key.popupWindowToken", new BinderWrapper(this.zzadT.zzoe()));
        zzf zzfVarZzja = zzja();
        if (zzfVarZzja.zziU() != null) {
            bundle.putBundle("com.google.android.gms.games.key.signInOptions", zzvc.zza(zzfVarZzja.zziU(), zzfVarZzja.zziV(), Executors.newSingleThreadExecutor()));
        }
        return bundle;
    }

    public void zzi(zza.zzb<Notifications.InboxCountResult> zzbVar) throws RemoteException {
        zzjb().zzt(new InboxCountsLoadedBinderCallback(zzbVar), (String) null);
    }

    public void zzi(zza.zzb<Snapshots.DeleteSnapshotResult> zzbVar, String str) throws RemoteException {
        zzjb().zzr(new SnapshotDeletedBinderCallbacks(zzbVar), str);
    }

    public void zzj(zza.zzb<GamesMetadata.LoadExtendedGamesResult> zzbVar, String str) throws RemoteException {
        zzjb().zze(new ExtendedGamesLoadedBinderCallback(zzbVar), str);
    }

    public void zzk(zza.zzb<GamesMetadata.LoadGameInstancesResult> zzbVar, String str) throws RemoteException {
        zzjb().zzf(new GameInstancesLoadedBinderCallback(zzbVar), str);
    }

    public void zzl(View view) {
        this.zzadT.zzm(view);
    }

    public void zzl(zza.zzb<GamesMetadata.LoadGameSearchSuggestionsResult> zzbVar, String str) throws RemoteException {
        zzjb().zzq(new GameSearchSuggestionsLoadedBinderCallback(zzbVar), str);
    }

    public void zzm(zza.zzb<Players.LoadXpForGameCategoriesResult> zzbVar, String str) throws RemoteException {
        zzjb().zzs(new PlayerXpForGameCategoriesLoadedBinderCallback(zzbVar), str);
    }

    public void zzn(zza.zzb<Invitations.LoadInvitationsResult> zzbVar, String str) throws RemoteException {
        zzjb().zzk(new InvitationsLoadedBinderCallback(zzbVar), str);
    }

    public void zznA() {
        try {
            zzjb().zzx(this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public Intent zznB() {
        try {
            return zzjb().zznB();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zznC() {
        try {
            return zzjb().zznC();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public int zznD() {
        try {
            return zzjb().zznD();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return 4368;
        }
    }

    public String zznE() {
        try {
            return zzjb().zznE();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public int zznF() {
        try {
            return zzjb().zznF();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public Intent zznG() {
        try {
            return zzjb().zznG();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public int zznH() {
        try {
            return zzjb().zznH();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public int zznI() {
        try {
            return zzjb().zznI();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public int zznJ() {
        try {
            return zzjb().zznJ();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public int zznK() {
        try {
            return zzjb().zznK();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return -1;
        }
    }

    public void zznL() {
        if (isConnected()) {
            try {
                zzjb().zznL();
            } catch (RemoteException e) {
                GamesLog.zzr("GamesClientImpl", "service died");
            }
        }
    }

    public void zzno() {
        try {
            zzjb().zza(new PopupLocationInfoBinderCallbacks(this.zzadT), this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public String zznp() {
        try {
            return zzjb().zznp();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public String zznq() {
        if (this.zzadR != null) {
            return this.zzadR.getPlayerId();
        }
        try {
            return zzjb().zznq();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Player zznr() {
        zzfc();
        synchronized (this) {
            if (this.zzadR == null) {
                try {
                    PlayerBuffer playerBuffer = new PlayerBuffer(zzjb().zznN());
                    try {
                        if (playerBuffer.getCount() > 0) {
                            this.zzadR = (PlayerEntity) playerBuffer.get(0).freeze();
                        }
                        playerBuffer.release();
                    } catch (Throwable th) {
                        playerBuffer.release();
                        throw th;
                    }
                } catch (RemoteException e) {
                    GamesLog.zzr("GamesClientImpl", "service died");
                }
            }
        }
        return this.zzadR;
    }

    public Game zzns() {
        zzfc();
        synchronized (this) {
            if (this.zzadS == null) {
                try {
                    GameBuffer gameBuffer = new GameBuffer(zzjb().zznP());
                    try {
                        if (gameBuffer.getCount() > 0) {
                            this.zzadS = (GameEntity) gameBuffer.get(0).freeze();
                        }
                        gameBuffer.release();
                    } catch (Throwable th) {
                        gameBuffer.release();
                        throw th;
                    }
                } catch (RemoteException e) {
                    GamesLog.zzr("GamesClientImpl", "service died");
                }
            }
        }
        return this.zzadS;
    }

    public Intent zznt() {
        try {
            return zzjb().zznt();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zznu() {
        try {
            return zzjb().zznu();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zznv() {
        try {
            return zzjb().zznv();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public Intent zznw() {
        try {
            return zzjb().zznw();
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public void zznx() {
        try {
            zzjb().zzv(this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zzny() {
        try {
            zzjb().zzw(this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zznz() {
        try {
            zzjb().zzy(this.zzadW);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public Intent zzo(String str, int i) {
        try {
            return zzjb().zzv(str, i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
            return null;
        }
    }

    public void zzo(zza.zzb<Status> zzbVar, String str) throws RemoteException {
        zzjb().zzj(new NotifyAclUpdatedBinderCallback(zzbVar), str);
    }

    public void zzp(zza.zzb<Notifications.GameMuteStatusLoadResult> zzbVar, String str) throws RemoteException {
        zzjb().zzi(new GameMuteStatusLoadedBinderCallback(zzbVar), str);
    }

    public void zzp(String str, int i) {
        this.zzadP.zzp(str, i);
    }

    public void zzq(String str, int i) {
        try {
            zzjb().zzq(str, i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }

    public void zzr(String str, int i) {
        try {
            zzjb().zzr(str, i);
        } catch (RemoteException e) {
            GamesLog.zzr("GamesClientImpl", "service died");
        }
    }
}
