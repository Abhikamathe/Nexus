
import React, { useEffect, useState } from 'react';
import { getAllCategories } from '../services/categoryService';
import './Categories.css';

function Categories() {

    const [categories, setCategories] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');

    useEffect(() => {

        const fetchCategories = async () => {
            try {
                const data = await getAllCategories();
                setCategories(data);
            } catch (err) {
                console.error('Category Error:', err);
                setError('Unable to load categories. Please try again.');
            } finally {
                setLoading(false);
            }
        };

        fetchCategories();

    }, []);

    if (loading) {
        return <h2 style={{ textAlign: 'center', padding: '50px' }}>
            Loading Categories...
        </h2>;
    }

    if (error) {
        return <h2 style={{ textAlign: 'center', padding: '50px', color: 'red' }}>
            {error}
        </h2>;
    }

    return (
        <div className="categories-page">

            <h1>Explore Categories</h1>
            <p>Choose a category to discover products</p>

            <div className="category-grid">

                {categories.map((category) => (
                    <div className="category-card" key={category.id}>

                        <span>🛍️</span>

                        <h3>{category.name}</h3>

                        <p>{category.description}</p>

                    </div>
                ))}

            </div>

            {categories.length === 0 && (
                <p>No categories available.</p>
            )}

        </div>
    );
}

export default Categories;
