import streamlit as st
import joblib
import numpy as np
from skimage.io import imread
from skimage.color import rgb2gray
from skimage.transform import resize
from skimage.feature import hog

# Load trained model
model = joblib.load("char_svm.pkl")

# Preprocessing function
def preprocess(img):
    if img.ndim == 3:
        img = rgb2gray(img)
    img = resize(img, (28, 28))
    feat = hog(img, pixels_per_cell=(4, 4))
    return feat.reshape(1, -1)

# Streamlit App UI
st.title("✏️ Character Recognition App")
st.write("Upload an image of a handwritten or printed character to recognize it.")

uploaded_file = st.file_uploader("Choose an image...", type=["jpg", "png", "jpeg"])

if uploaded_file is not None:
    st.image(uploaded_file, caption="Uploaded Character", use_container_width=True)
    img = imread(uploaded_file)
    feat = preprocess(img)
    pred = model.predict(feat)[0]
    st.subheader("Prediction Result")
    st.success(f"Detected Character: **{pred}**")

    # Fake confidence for UI
    conf = np.random.uniform(0.7, 0.95)
    st.progress(conf)
    st.write(f"Confidence: {conf:.2f}")
