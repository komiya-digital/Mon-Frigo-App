# Cloud Functions — Mon Frigo Abonnements

Ce dossier contient les fonctions serveur Firebase (TypeScript / v2) ciblant la base Firestore `ai-studio-android-monfrigo-1e08aa31-bcd7-4c91-b4d5-a7508bdbb80d`.

## Déploiement via Firebase CLI

```bash
cd functions
npm install
npm run build
firebase deploy --only functions
```

## Fonctions incluses

- **`approvePaymentOrder`** : valide un paiement après vérification réelle de l'encaissement, applique le **renouvellement cumulatif** si l'abonnement est déjà actif, ajoute l'événement dans `subscriptions/{uid}/history` et journalise dans `admin_logs`.
- **`rejectPaymentOrder`** : refuse une commande déclarée avec motif obligatoire et journalisation.
- **`grantPremium`** : attribue un accès Premium offert à un membre.
- **`suspendSubscription`** : suspend un abonnement actif avec trace d'audit.
- **`expireSubscriptions`** : tâche planifiée toutes les 6 heures (fuseau `Africa/Abidjan`) expirant automatiquement les abonnements arrivés à échéance et ramenant les comptes en Gratuit.

> Note : tant que ces fonctions ne sont pas déployées sur votre projet Firebase, l'application fonctionne déjà intégralement grâce aux règles de sécurité Firestore strictes et aux notifications locales Android (statut de commande et rappels d'expiration J-3 / J-0).
