
import React from 'react';
import './Home.css';

function Home() {
    const categories = [
        { name: "Electronics", icon: "💻" },
        { name: "Furniture", icon: "🪑" },
        { name: "Fashion", icon: "👕" },
        { name: "Books", icon: "📚" },
        { name: "Sports", icon: "⚽" },
        { name: "Vehicles", icon: "🚗" },
        { name: "Mobile Phones", icon: "📱" },
        { name: "Computers", icon: "🖥️" },
        { name: "Home Appliances", icon: "🏠" },
        { name: "Photography", icon: "📷" },
        { name: "Gardening", icon: "🌱" },
        { name: "Toys and Games", icon: "🧸" },
        { name: "Musical Instruments", icon: "🎸" },
        { name: "Real Estate", icon: "🏡" },
        { name: "Accessories", icon: "👜" }
    ];

    return (
        <div className="home-page">
            <section className="hero-section">
                <div className="hero-text">
                    <span className="hero-tag">WELCOME TO NEXUX</span>
                    <h1>
                        Buy and Sell
                        <span>Your Products</span>
                    </h1>
                    <p>
                        Discover amazing products, explore new categories
                        and connect with buyers and sellers.
                        Your marketplace journey starts here!
                    </p>
                </div>
                <div className="hero-visual">
                    <div className="visual-circle">🛍️</div>
                </div>
            </section>

            <section className="categories-section" id="categories">
                <h2>Explore Popular Categories</h2>
                <p>Discover amazing products from our categories</p>

                <div className="category-grid">
                    {categories.map((category, index) => (
                        <div className="category-card" key={index}>
                            <span>{category.icon}</span>
                            <h3>{category.name}</h3>
                        </div>
                    ))}
                </div>
            </section>
        </div>
    );
}

export default Home;
