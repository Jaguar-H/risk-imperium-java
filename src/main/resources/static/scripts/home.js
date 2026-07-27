import { createRoom, joinLobby } from "./server_calls.js";

const joinRoomBtn = document.querySelector("#join-room-btn");
const actionsPanel = document.querySelector("#actions-panel");
const joinForm = document.querySelector("#join-room");
const quickPlayBtn = document.querySelector("#quick-play-btn");
const createRoomBtn = document.querySelector("#create-room-btn");

quickPlayBtn.addEventListener("click", async () => {
  const res = await createRoom("PUBLIC");

  if (res.ok) {
    globalThis.location = res.url;
    return;
  }

  invalidRoomIdNotification("Could not start quick play..");
});

createRoomBtn.addEventListener("click", async () => {
  const res = await createRoom("PRIVATE");

  if (res.ok) {
    globalThis.location = res.url;
    return;
  }

  invalidRoomIdNotification("Could not create room..");
});

joinRoomBtn.addEventListener("click", () => {
  actionsPanel.classList.add("disable-join");
  joinForm.classList.toggle("disable-join");
  const input = document.querySelector("#join-form input");
  input.focus();
});

const form = document.querySelector("#join-form");

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const formData = new FormData(form);
  const roomId = formData.get("roomId");

  const res = await joinLobby(roomId);

  if (res.ok) {
    globalThis.location = res.url;
    return;
  }

  form.reset();
  invalidRoomIdNotification("Room is not available..");
});

const invalidRoomIdNotification = (message, type = "info", duration = 2000) => {
  let notifyTimer = 0;

  const notification = document.querySelector("#notification-container");
  notification.className = `notification ${type}`;
  const paragraph = notification.querySelector("#notification-text");
  paragraph.textContent = message;

  clearTimeout(notifyTimer);

  notifyTimer = setTimeout(() => {
    notification.classList.remove(type);
  }, duration);
};
